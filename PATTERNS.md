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