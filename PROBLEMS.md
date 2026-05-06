Başlangıç Kodunun Sorunları

Tespit Edilen Sorunlar

1. if-else Zinciri
Yeni bir bildirim tipi eklemek için (örneğin WhatsApp-Telegram) mevcut kodu 
açıp if-else zincirine yeni bir blok eklemek gerekiyor.Bu hataya açık ve çok fazla tip eklemek gerektiğinde çok uğraştırıcı.

2. God Class (Tanrı Sınıf)
NotificationService sınıfı hem email, hem SMS, hem push bildirimlerinin 
tüm mantığını tek başına taşıyor. Tek sınıf çok fazla sorumluluk üstleniyor.Yapılması gereken her şeye tek bir sınıf bakıyor.

3. Açık/Kapalı Prensibine Aykırılık (OCP)
Sistemi genişletmek için mevcut kodu değiştirmek zorunda kalıyoruz.Yeni bir tip ekleneceğinde her seferinde yeni bir if bloğu açmak zorunda kalıyoruz bu da mevcut kodun bozulması demek oluyor.Sınıf mantığı ile tip eklemekten yani OCP den uzak bir yaklaşım.

4. Tekrar Eden Kod 
Her bildirim tipinde benzer adımlar tekrarlanıyor: bağlantı kurma, mesaj gönderme, onay mesajı. Bunlar ayrı sınıflarda olmalıydı.Sürekli aynı yapının her tip için yazılması hem zaman hem de verim kaybına yol açıyor.

5. Test Edilemezlik
Tek bir büyük sınıf olduğu için sadece email gönderimini ya da sadece sms gönderimini test etmek 
mümkün değil, tüm sınıfı test etmek gerekiyor.Bu durum ileride kodda bakım işlemlerini de neredeyse imkansız hale getiriyor.


AI Cevabı 

1. Single Responsibility Principle ihlali → Factory Method ile çözülür
NotificationService sınıfı email, SMS ve push bildirimlerinin hepsini biliyor. Her bildirim tipinin kendi sınıfı olmalı. Factory Method ile nesne yaratma sorumluluğu ayrılabilir.
2. Open/Closed Principle ihlali → Strategy Pattern ile çözülür
Yeni tip eklemek için mevcut kodu değiştirmek gerekiyor. Her bildirim tipi bir Strategy olarak tanımlanırsa, yeni tip eklemek mevcut kodu hiç değiştirmeden yapılabilir.
3. if-else zinciri → Factory Method veya Strategy ile çözülür
String karşılaştırmasına dayalı tip kontrolü kırılgan bir yapı. Enum veya polimorfizm kullanılmalı.
4. Tekrar eden kod yapısı → Template Method ile çözülür
Her bildirim tipinde "bağlan → gönder → onayla" adımları tekrarlanıyor. Bu ortak iskelet Template Method ile üst sınıfa taşınabilir.
5. Decorator fırsatı kaçırılmış
Loglama, şifreleme, retry gibi özellikler eklemek istensen tüm if bloklarını değiştirmek zorunda kalırsın. Decorator ile bu özellikler sarmallanabilir.
6. Tip güvenliği yok → Enum ile çözülür
"Email" ve "email" farklı davranır. String yerine Enum kullanılmalı.

AI Karşılaştırması

AI ın belirttiği sorunlar ile benim bulduğum sorunlar büyük ölçüde uyuşuyor.
Benim göremediğim 2 ek nokta vardı:

- Tip güvenliği sorunu: String ile tip kontrolü yapılmasının 
  hataya açık olduğunu ben fark etmemiştim, AI bunu tespit etti.
- Decorator fırsatı: loglama ve şifreleme ihtiyacını düşünmemiştim,
  bu konuda AI ek bir bakış açısı sundu.

Tekrar eden kod sorununu ben de görmüştüm ve AI bunu Template Method adlı metot ile çözülebileceğini doğruladı.

