from sentence_transformers import SentenceTransformer
from flask import Flask, request, jsonify
import ollama

# Embeddings model
embed_model = SentenceTransformer('intfloat/multilingual-e5-large')

# LLM client
llm_client = ollama.Client()
llm_model = "llama3.2:1b"

app = Flask(__name__)

@app.route("/embed", methods=["POST"])
def embed():
    data = request.json
    texts = data.get("texts", [])
    if not texts:
        return jsonify({"error": "No texts provided"}), 400
    embeddings = embed_model.encode(texts).tolist()
    return jsonify({"embeddings": embeddings})


@app.route("/generate", methods=["POST"])
def generate():
    data = request.json
    prompt = data.get("prompt", "")

    response = llm_client.generate(model=llm_model, prompt = prompt)
    print("Response from Ollama: ", response.response)
    return jsonify({"answer": response.response})

if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000)
