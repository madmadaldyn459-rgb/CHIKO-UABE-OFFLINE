import sys
import traceback

def get_message():
    try:
        import ArisuFxPy
        return "ARISUFXPY IMPORT SUCCESS!"
    except Exception:
        return traceback.format_exc()
