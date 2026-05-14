# Faz 3 - AI Kullanım Günlüğü

## Pair Programming Oturumu

### Ne Tartıştık?
Observer ve Strategy örüntülerinin bildirim sistemine entegrasyonunu 
AI ile birlikte tartıştık. Observer için doğru tetikleme noktasını,
Strategy için doğru arayüz tasarımını konuştuk.

## Prompt
"Observer ve Strategy örüntülerini bildirim sistemime ekledim. 
Observer yerine Mediator kullansaydım ne fark olurdu? 
Strategy yerine Command kullansaydım ne fark olurdu?"

## AI'ın Yanıtı (Özet)
- Observer vs Mediator: Observer tek yönlü bildirim için kullanılır.
  Mediator nesneler arası çok yönlü iletişim için. Bizim sistemimizde
  observer'lar sadece dinliyor, birbirleriyle konuşmuyor. Mediator
  gereksiz karmaşıklık eklerdi.
- Strategy vs Command: Command işlemleri kaydedip geri almak için.
  Strategy algoritmaları runtime'da değiştirmek için. Bildirim 
  geri alma ihtiyacımız olmadığı için Strategy doğru seçimdi.

## Ben Ne Uyguladım?
Observer ile NotificationFacade'e observer listesi ekledim. 
Bildirim gönderildikten sonra LogObserver ve StatisticsObserver
otomatik tetikleniyor. Yeni observer eklemek için mevcut kodu
değiştirmek gerekmiyor — OCP sağlandı.

Strategy ile farklı gönderme senaryoları oluşturdum.
SingleNotificationStrategy tek kanala, MultiNotificationStrategy
üç kanala birden gönderiyor.

## AI'ın Eksik veya Yanlış Önerdiği
AI Command örüntüsünü tamamen reddetti ancak ileride 
"gönderilen bildirimleri kaydet ve tekrar gönder" özelliği 
eklenirse Command kullanılabilir. Şu an için Strategy doğru
ama sistemin büyümesiyle Command ihtiyacı doğabilir.

## AI Olmadan Ne Kadar Sürerdi?
AI olmadan bu faz en az 4-5 saat sürerdi. Observer ve Strategy'nin
birlikte nasıl çalışacağını anlamak zaman alırdı. AI hangi örüntünün
nerede uygun olduğunu hızlıca açıkladı.

## AI Bizi Nerede Yanılttı?
AI başlangıçta Strategy arayüzüne fazla parametre eklenmesini 
önerdi. Facade'i direkt parametre olarak geçirmek yerine daha 
soyut bir yapı önerdi ancak bu sistemimizi gereksiz karmaşık 
yapardı. Daha basit olan çözümü biz tercih ettik.

## Süre
Bu faz yaklaşık 2-3 saat sürdü.