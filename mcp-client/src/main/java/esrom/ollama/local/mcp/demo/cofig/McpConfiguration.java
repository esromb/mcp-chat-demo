package esrom.ollama.local.mcp.demo.cofig;

import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.McpSyncClient;
import io.modelcontextprotocol.client.transport.customizer.McpSyncHttpClientRequestCustomizer;
import io.modelcontextprotocol.common.McpTransportContext;
import org.springaicommunity.mcp.security.client.sync.AuthenticationMcpTransportContextProvider;
import org.springaicommunity.mcp.security.client.sync.oauth2.http.client.OAuth2AuthorizationCodeSyncHttpRequestCustomizer;
import org.springaicommunity.mcp.security.client.sync.oauth2.http.client.OAuth2ClientCredentialsSyncHttpRequestCustomizer;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.mcp.customizer.McpClientCustomizer;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.client.*;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.web.SecurityFilterChain;

import java.net.URI;
import java.net.http.HttpRequest;
import java.util.List;

@Configuration
class McpConfiguration {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(Customizer.withDefaults())
                )
                .oauth2Login(Customizer.withDefaults())
                .oauth2Client(Customizer.withDefaults())
                .build();
    }

    @Bean
    ChatClient chatClient(ChatClient.Builder chatClientBuilder, List<McpSyncClient> mcpClients) {
        ToolCallbackProvider mcpToolProvider = SyncMcpToolCallbackProvider.builder()
                .mcpClients(mcpClients)
                .build();

       return chatClientBuilder.defaultTools(mcpToolProvider)
                .build();

    }


    @Bean
    public McpSyncHttpClientRequestCustomizer mcpHttpRequestCustomizer(
            AuthorizedClientServiceOAuth2AuthorizedClientManager clientServiceManager,
            ClientRegistrationRepository clientRegistrationRepository) {

        var authCodeCustomizer = new OAuth2AuthorizationCodeSyncHttpRequestCustomizer(
                clientServiceManager, clientRegistrationRepository, "okta");
        var clientCredsCustomizer = new OAuth2ClientCredentialsSyncHttpRequestCustomizer(
                clientServiceManager, "mcp-server");
        return (HttpRequest.Builder builder, String method, URI endpoint, String body, McpTransportContext context) -> {
            Object auth = context.get(AuthenticationMcpTransportContextProvider.AUTHENTICATION_KEY);

            if (auth instanceof OAuth2AuthenticationToken) {
                authCodeCustomizer.customize(builder, method, endpoint, body, context);
            } else {
                clientCredsCustomizer.customize(builder, method, endpoint, body, context);
            }
        };
    }

    @Bean
    McpClientCustomizer<McpClient.SyncSpec> syncClientCustomizer() {
        return (name, syncSpec) -> syncSpec
                .transportContextProvider(new AuthenticationMcpTransportContextProvider());
    }

    @Bean
    AuthorizedClientServiceOAuth2AuthorizedClientManager authorizedClientServiceOAuth2AuthorizedClientManager(
            ClientRegistrationRepository clientRegistrationRepository,
            OAuth2AuthorizedClientService authorizedClientService) {

        var authorizedClientProvider = OAuth2AuthorizedClientProviderBuilder.builder()
                .authorizationCode()
                .refreshToken()
                .clientCredentials()
                .build();

        var manager = new AuthorizedClientServiceOAuth2AuthorizedClientManager(
                clientRegistrationRepository, authorizedClientService);
        manager.setAuthorizedClientProvider(authorizedClientProvider);
        return manager;
    }

}