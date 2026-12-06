# Software Engineer Challenge - BTG Pactual

## Instructions

1. Read this document carefully before starting the activities.
2. You have 1 day to deliver the work plan (item 1).
3. You have up to 7 calendar days to complete the activities requested here.
   If you cannot complete everything, please deliver what has been done by the requested date.
4. Create a GitHub repository for your project and keep it public.
5. After completing the delivery steps, send an email with the subject "[BTG CHALLENGE] - YOUR FULL NAME" to: ****@btgpactual.com"
6. Feel free to use technologies, frameworks, and techniques not listed in the activities, or replace those you consider necessary. In your report, explain the changes and why they were made.
7. The application must be delivered running, with instructions on how to interact with it.
8. We recommend using Docker (http://www.docker.com) to assemble the environment (MongoDB, RabbitMQ, Web Application, etc.)
   If you choose Docker, create a single image with all containers and share it in your final report.

## Scope

Process orders and generate reports.

## Activities

1. Prepare and deliver a work plan.
   - Create your activities as tasks
   - Estimate hours
2. Build an application using the technology of your choice (JAVA, DOTNET, NODEJS)
3. Model and implement a database (PostgreSQL, MySQL, MongoDB).
4. Create a microservice that consumes data from a RabbitMQ queue and stores the data so you can list:
   - Total order amount
   - Number of orders per customer
   - List of orders placed by customer

Example message to be consumed:

```json
{
  "codigoPedido": 1001,
  "codigoCliente": 1,
  "itens": [
	{
	  "produto": "lápis",
	  "quantidade": 100,
	  "preco": 1.10
	},
	{
	  "produto": "caderno",
	  "quantidade": 10,
	  "preco": 1.00
	}
  ]
}
```

5. Create a REST API that allows querying the following information:
   - Total order amount
   - Number of orders per customer
   - List of orders placed by customer

6. A technical report explaining in summary form, considering:
   - Work plan (planned vs. actual)
   - If there is any deviation between the original plan and execution, explain what happened.
   - If the work plan was followed with no deviation, explain why.
   - Technologies used
   - Languages, versions, IDEs, OSs
   - Architecture diagram
   - Database modeling
   - Solution deployment diagram
   - Infrastructure diagram with the cloud resources used (machine, OS, specific products, etc.)
   - Evidence of functional application tests
   - Publish the generated code on your https://github.com/ profile
   - Include in the report:
	 - Your GitHub profile and the URL(s) where the generated code can be found
	 - References used
	 - Other items you consider relevant (frameworks, testing techniques, methodologies, etc.)
	 - If Docker was used to assemble the environment, publish final images on your http://hub.docker.com profile
	 - Include in the report: your Docker Hub profile and URL(s) where generated images can be found