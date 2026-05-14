# Bildirim Sistemi — Tasarım Örüntüleri Ödevi

## Projenin Ne Yaptığı
Bu proje, e-posta, SMS ve push bildirimi gönderen bir sistemdir.
Proje boyunca tasarım örüntüleri uygulanarak kod adım adım
geliştirilmiştir. Her faz yeni bir örüntü katmanı eklenmiştir.

## Konu Seçimi
**A — Bildirim Sistemi**
Tüm bildirim tipleri tek sınıfta if-else zincirleriyle yönetiliyordu.
Bu yapı God Class sorununa yol açıyor ve yeni tip eklemek mevcut
kodu kırıyordu. Tasarım örüntüleriyle bu sorunlar çözüldü.

## Kullanılan Tasarım Örüntüleri

### Faz 1 — Creational
**Factory Method**
Nesne yaratma sorumluluğunu NotificationFactory sınıfına taşıdı.
Yeni bildirim tipi eklemek için NotificationService'e dokunmak gerekmiyor.

### Faz 2 — Structural
**Decorator**
Mevcut sınıflara dokunmadan loglama özelliği eklendi.
LoggingDecorator istenen bildirimi sarar ve log basar.

**Facade**
Karmaşık alt sistemi tek bir arayüzden sunar.
NotificationFacade ile kullanıcı Factory ve Decorator detaylarını bilmek zorunda değil.

### Faz 3 — Behavioral
**Observer**
Bildirim gönderildiğinde LogObserver ve StatisticsObserver otomatik tetiklenir.
Yeni observer eklemek için mevcut kodu değiştirmek gerekmiyor.

**Strategy**
Farklı gönderme senaryoları runtime'da değiştirilebilir.
SingleNotificationStrategy tek kanala, MultiNotificationStrategy üç kanala gönderir.

## Mimari Diyagram
![Mimari Diyagram](docs/diagrams/phase3-uml.png)

## Nasıl Çalıştırılır

### Gereksinimler
- Java 17 veya üzeri
- Eclipse IDE

### Çalıştırma
1. Projeyi Eclipse'de aç
2. `src/com/notification/NotificationService.java` dosyasını aç
3. Run butonuna bas (yeşil play)

## Branch Yapısı
- `main` → temiz, merge edilmiş son durum
- `phase-1` → Factory Method uygulaması
- `phase-2` → Decorator ve Facade uygulaması
- `phase-3` → Observer ve Strategy uygulaması