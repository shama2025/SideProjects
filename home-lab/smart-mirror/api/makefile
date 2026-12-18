MODEL := gemma3:4b

.PHONY: model-run model-start

model-run:
	ollama run $(MODEL)

model-restart:
	ollama serve

start:
	brew services start mysql

stop:
	brew services stop mysql

restart:
	brew services restart mysql