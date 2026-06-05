# basic-kaka-consumer-asyncapi
This repo contains a basic Spring Boot App with a simple Kafka Consumer and a AsyncApi file to specify the format of the topic and message consumed.
You can easily use the AsyncAPI with Microcks to have a mock producer in this topic.

As described in the coworkers-asyncapi.yaml file, the app is dedicated to receive incoming message from the coworker topic.
Using [this doc from Microcks](https://microcks.io/documentation/tutorials/first-asyncapi-mock/) you can easily have a mock producer to test your message consumption.
