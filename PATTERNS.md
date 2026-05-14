# Kullanılan Tasarım Örüntüleri

## Faz 1: Factory Method

### Nerede Kullanıldı?
NotificationFactor sınıfında kullanıldı.NotificationService artık 
hangi bildirim nesnesinin yaratılacağını bilmiyor, bu kararı 
Factory'ye bırakıyor nesne üretme onu ilgilendirmiyor.

### Neden Kullandım?
Başlangıç kodunda tüm bildirim tipleri tek bir sınıfta if-else 
zinciriyle yönetiliyordu. Yeni bir tip eklemek için mevcut kodu 
değiştirmek,yeni bir else if bloğu eklemek gerekiyordu. Factory Method ile nesne yaratma 
sorumluluğu ayrı bir sınıfa taşındı.

### Ne Kazandım?
- Yeni bir bildirim tipi eklemek için NotificationService'e dokunmak gerekmiyor.
- Her bildirim tipi kendi sınıfında, sorumluluklar ayrıldı.
- Kod daha okunabilir ve bakımı kolay hale geldi.
- OCP (Açık/Kapalı Prensibi) sağlandı.

### UML Diyagramı
[Faz 1 UML](docs/diagrams/phase1-uml.png)




## Faz 2: Decorator

### Nerede Kullanıldı?
LoggingDecorator sınıfınd kullanıldı. Mevcut bildirim sınıflarına 
hiç dokunmadan loglama özelliği eklendi.

### Neden Kullandım?
Loglama özelliğini EmailNotification, SMSNotification ve 
PushNotification sınıflarının içine yazmak OCP'yi ihlal ederdi. 
Decorator ile mevcut kodu değiştirmeden yeni özellik ekledim.

### Ne Kazandım?
- Mevcut sınıflara dokunmadan yeni özellik eklendi
- Loglama istenmeyen durumlarda decorator sarılmaz, esnek yapı
- İleride şifreleme gibi yeni decorator'lar kolayca eklenebilir

---

## Faz 2: Facade

### Nerede Kullanıldı?
NotificationFacade sınıfında kullanıldı. Factory, Decorator ve bildirim 
sınıflarının karmaşık yapısını tek bir arayüzden sunuyor.

### Neden Kullandım?
Sistemi kullanan kod her seferinde Factory'den nesne alıp 
Decorator ile sarıp göndermek zorunda kalıyordu. Facade ile 
bu karmaşıklık gizlendi.

### Ne Kazandım?
- Sistemi kullanmak çok basitleşti
- sendWithLogging ve sendSimple ile iki farklı kullanım senaryosu
- Alt sistemdeki değişiklikler dışarıyı etkilemiyor




## Faz 3: Observer

### Nerede Kullanıldı?
NotificationFacade içinde observer listesi tutuluyor. 
LogObserver ve StatisticsObserver bildirim gönderildikten 
sonra otomatik tetikleniyor.

### Neden Kullandım?
Bildirim gönderildiğinde ilgili tüm bileşenlerin haberdar olması 
gerekiyordu. Observer ile Facade'e hiç dokunmadan yeni observer 
eklenebiliyor — OCP sağlandı.

### Ne Kazandım?
- Yeni observer eklemek için mevcut kodu değiştirmek gerekmiyor
- Log ve istatistik sorumluluğu ayrı sınıflara taşındı
- Sistem gerçekten genişletilebilir hale geldi

---

## Faz 3: Strategy

### Nerede Kullanıldı?
NotificationService içinde kullanıldı. SingleNotificationStrategy tek 
kanala, MultiNotificationStrategy üç kanala birden gönderiyor.

### Neden Kullandım?
Farklı gönderme senaryoları runtime'da değişebilmeli. Strategy 
ile yeni senaryo eklemek için mevcut kodu değiştirmek gerekmiyor.

### Ne Kazandım?
- Gönderme stratejisi runtime'da değiştirilebiliyor
- Yeni strateji eklemek için mevcut kodu değiştirmek gerekmiyor
- OCP en net bu örüntüde gösterildi

### OCP Gösterimi
Yeni bir strateji eklemek için sadece NotificationStrategy 
interface'ini implement eden yeni bir sınıf yazmak yeterli.
NotificationService veya NotificationFacade'e hiç 
dokunmak gerekmiyor.
