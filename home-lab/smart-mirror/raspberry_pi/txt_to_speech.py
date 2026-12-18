import pyttsx3

engine = pyttsx3.init()
engine.setProperty('voice', 'com.apple.voice.compact.en-GB.Daniel')
engine.setProperty('rate', 205)

def text_to_speech(text):
    engine.say(text)
    engine.runAndWait()