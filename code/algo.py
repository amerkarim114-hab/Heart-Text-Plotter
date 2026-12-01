# Heart Text Plotter. Author: Amer Karim
def heart(msg: str, w: int) -> str:
    o = ""
    k = 0
    n = len(msg)
    for r in range(0, 25):
        for c in range(0, w):
            u = (c * 2 - w) * 150 // w
            v = (12 - r) * 12
            f = (u * u + v * v - 10000) * (u * u + v * v - 10000) * (u * u + v * v - 10000) - 100 * u * u * v * v * v
            if f <= 0:
                o = o + chr(ord(msg[k % n]))
                k = k + 1
            else:
                o = o + " "
        o = o + chr(10)
    return o

def main():
    print(heart("FOREVER YOURS", 60))

main()
