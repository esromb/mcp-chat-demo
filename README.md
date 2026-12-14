
Install ollama and run standalone llama 3.1:

```
ollama run llama3.1

```
#To inspect MCP server run the below code

```
npx @modelcontextprotocol/inspector
```

Start Authorization-server first then mcp-server and last mcp-client. The mcp-server depends on authorization server and mcp-client depends on mcp-server for mcp tools discovery and initialization. 

#Run MCP Inspector:

```
npx @modelcontextprotocol/inspector http://localhost:8081/mcp       

```



<img width="531" height="284" alt="image" src="https://github.com/user-attachments/assets/27b92f29-5d63-4041-8214-9015b2ac3641" />


click on Tools after connecting to your mcp server:

<img width="1450" height="786" alt="image" src="https://github.com/user-attachments/assets/cdf4e8e9-9fb4-4bae-972c-c856ca04a35b" />

Authenticate the user with okta account I created for this project

<img width="1210" height="637" alt="image" src="https://github.com/user-attachments/assets/eccf7f39-3b57-4967-9466-aeedc0053934" />

Once authenticated you will see something like this:

<img width="1466" height="832" alt="image" src="https://github.com/user-attachments/assets/9b002489-8702-4407-8da7-1c44ed1194d1" />




Click execute tools

<img width="1507" height="632" alt="image" src="https://github.com/user-attachments/assets/9a664a10-4a3e-4fe3-bb43-999b37eb2ce3" />

After starting both mcp client (port 8082) and server (port 8081) and request insomnia you should see list of experience pre-poplulated in the DB

#Request Payload

```
Please list out all experience for Esrom from all providers

```

Response:

```
Based on the tool call response, here is the list of experiences for Esrom from all providers:

* Alpha Omega: January 20, 2023 - present
* Incomm Payment: September 20, 2022 - January 20, 2023

```
This Data is pre-populated in the mcp server with the following liquibase change log file mcp-server/src/main/resources/database/changelog/001-create-experience.yaml

```
databaseChangeLog:
  - changeSet:
      id: 001
      author: esromb
      preConditions:
        - dbms:
            type: postgresql
      changes:
        - createTable:
            tableName: experience
            columns:
              - column:
                  name: id
                  type: BIGINT
                  autoIncrement: true
                  constraints:
                    primaryKey: true
              - column:
                  name: company_name
                  type: VARCHAR(250)
              - column:
                  name: start_date
                  type: DATE
              - column:
                  name: end_date
                  type: DATE
              - column:
                  name: current
                  type: BOOLEAN

```

Insomnia request with ouath2 update:


<img width="1280" height="720" alt="image" src="https://github.com/user-attachments/assets/fa2b7f8d-d0a0-42c0-81de-cb826e87c35d" />



