# Faz 1 - AI Kullanım Günlüğü

## Prompt
"Bu Java kodunda hangi tasarım sorunlarını görüyorsun? 
Hangi tasarım örüntüleri bu sorunları çözebilir? 
Her sorun için kısa bir açıklama yaz."

## AI'ın Yanıtı (Özet)
- Single Responsibility ihlali - Factory Method ile çözülebilir
- Open/Closed Principle ihlali - Strategy Pattern ile çözülebilir
- if-else zinciri - Factory Method veya Enum ile çözülebilir
- Tekrar eden kod - Template Method ile çözülebilir
- Decorator fırsatı kaçırılmış - loglama/şifreleme için
- Tip güvenliği yok - Enum kullanılmalı

## Ben Ne Uyguladım?
Factory Method örüntüsünü uyguladım. AI'ın önerdiği çözümü 
direkt kopyalamadım, önce mantığını anladım sonra kendi elimle yazdım.

Notification interface'i oluşturdum, her bildirim tipi için 
ayrı sınıf yazdım (EmailNotification, SMSNotification, 
PushNotification). NotificationFactory sınıfı nesne yaratma 
kararını veriyor, NotificationService sadece Factory'ye soruyor.

## AI'dan Farklı Yaptığım
AI tip güvenliği için Enum önerdi ancak ben type.toLowerCase() 
kullanarak büyük/küçük harf sorununu çözdüm. Bu daha basit 
ve işlevsel bir yaklaşım oldu.

## Süre
Bu faz yaklaşık 2 saat sürdü.