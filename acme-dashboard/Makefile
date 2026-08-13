.PHONY: help install clean test run lint format

.DEFAULT_GOAL := help

PNPM ?= pnpm

help: ## Display this help message
	@awk 'BEGIN {FS = ":.*?## "} /^[a-zA-Z_-]+:.*?## / {printf "\033[36m%-15s\033[0m %s\n", $$1, $$2}' $(MAKEFILE_LIST)

install: ## Install dependencies
	$(PNPM) install

clean: ## Remove build output
	rm -rf .next node_modules/.cache

test: ## Typecheck the app
	$(PNPM) typecheck

run: ## Start the Next.js dev server
	$(PNPM) dev

lint: ## Run ESLint
	$(PNPM) lint

format: ## Apply ESLint autofixes
	$(PNPM) format
