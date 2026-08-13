.PHONY: help install clean test lint format run run-service run-dashboard \
	prod prod-down prod-logs dev dev-down dev-logs

.DEFAULT_GOAL := help

SERVICE_DIR ?= acme-service
DASHBOARD_DIR ?= acme-dashboard
COMPOSE ?= docker compose
COMPOSE_PROD ?= $(COMPOSE) -f compose.yaml
COMPOSE_DEV ?= $(COMPOSE) -f compose.dev.yaml

help: ## Display this help message
	@awk 'BEGIN {FS = ":.*?## "} /^[a-zA-Z_-]+:.*?## / {printf "\033[36m%-18s\033[0m %s\n", $$1, $$2}' $(MAKEFILE_LIST)

install: ## Install dependencies (service + dashboard)
	@$(MAKE) -C $(SERVICE_DIR) install
	@$(MAKE) -C $(DASHBOARD_DIR) install

clean: ## Clean build outputs (service + dashboard)
	@$(MAKE) -C $(SERVICE_DIR) clean
	@$(MAKE) -C $(DASHBOARD_DIR) clean

test: ## Run tests (service + dashboard)
	@$(MAKE) -C $(SERVICE_DIR) test
	@$(MAKE) -C $(DASHBOARD_DIR) test

lint: ## Lint service and dashboard
	@$(MAKE) -C $(SERVICE_DIR) lint
	@$(MAKE) -C $(DASHBOARD_DIR) lint

format: ## Format service and dashboard
	@$(MAKE) -C $(SERVICE_DIR) format
	@$(MAKE) -C $(DASHBOARD_DIR) format

run-service: ## Start the Spring backend
	@$(MAKE) -C $(SERVICE_DIR) run

run-dashboard: ## Start the Next.js dashboard
	@$(MAKE) -C $(DASHBOARD_DIR) run

run: ## Show how to run both apps locally
	@echo "Start each app in its own terminal:"
	@echo "  make run-service"
	@echo "  make run-dashboard"
	@echo ""
	@echo "Or with Docker:"
	@echo "  make prod    # production images"
	@echo "  make dev     # development with bind mounts"

prod: ## Build and start the production Compose stack
	$(COMPOSE_PROD) up --build -d

prod-down: ## Stop the production Compose stack
	$(COMPOSE_PROD) down

prod-logs: ## Tail production Compose logs
	$(COMPOSE_PROD) logs -f

dev: ## Build and start the development Compose stack
	$(COMPOSE_DEV) up --build

dev-down: ## Stop the development Compose stack
	$(COMPOSE_DEV) down

dev-logs: ## Tail development Compose logs
	$(COMPOSE_DEV) logs -f
