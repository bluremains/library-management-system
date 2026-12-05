# Library Management System

برنامج لإدارة مكتبة: أمين المكتبة يسجّل دخول، يضيف كتب وأعضاء، ويسجّل استعارة وإرجاع كتاب. مكتوب بـ Java Swing مع MySQL.

## التشغيل (لكل واحدة)

1. IntelliJ ← **Get from VCS** ← الصقي لينك الريبو ← Clone.
2. انسخي `config.properties.example` باسم `config.properties` واكتبي باسورد MySQL بتاعك. الملف ده مش بيترفع على GitHub، وممنوع تبعتيه لحد.
3. افتحي `database/schema.sql` في MySQL Workbench وشغّليه (البرق ⚡). هيعمل الداتابيز `library` بالجداول وبيانات تجريبية.
4. في IntelliJ: لو ظهرت رسالة Maven دوسي **Load Maven Changes** أو **Ctrl + Shift + O**.
5. شغّلي `Main` (المثلث الأخضر). هتفتح نافذة، دوسي **Enter (temporary)**.

حساب الدخول (بعد ما شاشة الدخول تتعمل): `admin` / `admin123`

## الهيكل

```
ui     الشاشات (Swing)           ui/BooksPanel.java فيها مثال شغال، اتفرجي عليه
dao    الكلام مع الداتابيز (SQL)  كل DAO ملف لواحدة بس
model  الكلاسات                   Book, Member, Loan, User
util   أدوات                      DBConnection, PasswordHasher, Session
```

القاعدة: الشاشة بتكلّم الـ DAO، والـ DAO بيكلّم الداتابيز. الشاشة مبتكتبش SQL.

## الجداول

| الجدول | أهم الأعمدة |
|---|---|
| users | user_id, username, password_hash, full_name |
| books | book_id, title, author, category, total_copies, available_copies |
| members | member_id, full_name, phone, email, joined_date |
| loans | loan_id, book_id, member_id, borrow_date, due_date, return_date (فاضي = لسه مرجعش) |
