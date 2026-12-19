.PHONY: build run

build:
	./mvnw clean package

run:
	java -jar target/pxp0p.jar
