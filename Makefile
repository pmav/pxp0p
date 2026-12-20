.PHONY: build run

build:
	docker build -t pxp0p .

run:
	mkdir -p output
	docker run --rm -v "$(CURDIR)/output:/app/tmp:Z" pxp0p
