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


