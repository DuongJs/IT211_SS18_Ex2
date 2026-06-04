import urllib.request, urllib.error
import json
try:
    req = urllib.request.Request("http://localhost:8080/api/auth/login", data=b'{"username":"admin"}', headers={"Content-Type":"application/json"})
    token = urllib.request.urlopen(req).read().decode("utf-8")
    print("GOT TOKEN: " + token)
    req2 = urllib.request.Request("http://localhost:8080/api/products", data=b'{"name":"Tra Sua", "price": 50000}', headers={"Content-Type":"application/json", "Authorization": "Bearer " + token})
    res2 = urllib.request.urlopen(req2).read().decode("utf-8")
    print("CREATE PRODUCT: " + res2)
except urllib.error.HTTPError as e:
    print("HTTP ERROR:", e.code, e.read().decode())
except Exception as e:
    print("ERROR:", e)

