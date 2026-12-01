// Heart Text Plotter. Author: Amer Karim
#include <iostream>
#include <string>
#include <vector>

std::string heart(std::string msg, long long w) {
  std::string o = "";
  long long k = 0;
  long long n = (long long)msg.size();
  for (long long r = 0; r < 25; r++) {
    for (long long c = 0; c < w; c++) {
      long long u = ((((c * 2) - w) * 150)/w);
      long long v = ((12 - r) * 12);
      long long f = ((((((u * u) + (v * v)) - 10000) * (((u * u) + (v * v)) - 10000)) * (((u * u) + (v * v)) - 10000)) - (((((100 * u) * u) * v) * v) * v));
      if ((f <= 0)) {
        o = (o + std::string(1,(char)((long long)(unsigned char)msg[(k%n)])));
        k = (k + 1);
      } else {
        o = (o + " ");
      }
    }
    o = (o + std::string(1,(char)(10)));
  }
  return o;
}
int main() {
  std::cout << heart("FOREVER YOURS", 60) << "\n";
  return 0;
}
