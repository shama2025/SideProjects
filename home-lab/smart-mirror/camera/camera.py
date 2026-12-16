# This file will focus on taking a picture and writing that picture as bytes and send it to a sping boot api
import requests
import base64
from datetime import datetime, timezone

API_URL = "http://localhost:8080"

def read_image(image_path="avery_image_1.jpg"):
    with open(image_path,"rb") as f:
        image_bytes = f.read()
    return image_bytes    


def call_smart_mirror():
    image_bytes = read_image()
    image_base64 = base64.b64encode(image_bytes).decode("utf-8")
    question = "Does this outfit look good on me?"

    headers={
        "Content-type": "application/json"
    }

    body = {
        "chatId": 0,
        "question": question,
        "imageBytes": image_base64,
        "chatDateTime": datetime.now(timezone.utc).replace(tzinfo=None).isoformat()
    }

    response = requests.post(f"{API_URL}/home-lab/smart-mirror",headers=headers,json=body)


    print(response.json()['response'])
    print(response.json()['chatDateTime'])

call_smart_mirror()
