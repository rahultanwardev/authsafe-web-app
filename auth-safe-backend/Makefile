APP_NAME := authsafe-backend
BUILD_DIR := build

.PHONY: build clean

build:
	./mvnw clean package -DskipTests
	mkdir -p $(BUILD_DIR)
	cp target/*.jar $(BUILD_DIR)/$(APP_NAME).jar

clean:
	./mvnw clean
	rm -rf $(BUILD_DIR)
