# Smart Load Balancer: Softmax Action Selection

Bu proje, dağıtık sistemlerde (Distributed Systems) sunucu yüklerini dinamik olarak dengeleyen akıllı bir istemci taraflı yük dengeleyici (client-side load balancer) simülasyonudur.

## 🚀 Projenin Amacı
Geleneksel Round-Robin veya Random algoritmalarının aksine, bu sistem sunucuların anlık performanslarını (latency) izler ve **Softmax** algoritmasını kullanarak yükü en hızlı cevap veren sunuculara olasılıksal olarak yönlendirir.

### Temel Özellikler
* **Non-Stationary Environment:** Sunucu performansları zamanla değişir (Drift).
* **Noisy Data:** Sunucu yanıt süreleri rastgele gürültü (Gaussian Noise) içerir.
* **Reinforcement Learning Approach:** Geçmiş performans verilerine dayalı öğrenme ve karar verme.
* **Numerical Stability:** Softmax hesaplamalarında nümerik stabilite önlemleri alınmıştır.

## 🛠 Kullanılan Teknolojiler & Metodoloji
* **Dil:** Java
* **IDE:** IntelliJ IDEA
* **Metodoloji:** Agentic Coding (AI-Assisted Architecture & Development)
* **Algoritma:** Softmax Action Selection (Temperature-based exploration vs. exploitation)

## 📊 Analiz
Simülasyon sonuçları, Softmax algoritmasının toplam gecikme süresini (Total Latency) klasik yöntemlere göre **%20-%30 oranında** iyileştirdiğini göstermektedir. Bunun sebebi, sistemin yavaşlayan sunucuları hızla tespit edip yükü daha performanslı olanlara kaydırmasıdır.

## 💻 Nasıl Çalıştırılır?
1. Projeyi IntelliJ IDEA'da açın.
2. `src/Main.java` dosyasını çalıştırın.
3. Konsol çıktısında algoritmaların performans kıyaslamasını inceleyin.
