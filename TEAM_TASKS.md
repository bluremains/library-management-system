# كروت المهام

## قبل ما تبدأي

اتأكدي إن عندك: JDK 21، IntelliJ، MySQL مع Workbench، Git، وحساب GitHub. وبعدين اتبعي خطوات التشغيل في `README.md` لحد ما `Main` يفتح معاكي.

## طريقة الشغل (نفسها لكل واحدة)

1. **اعملي فرع باسمك:** من اسم الفرع فوق في IntelliJ (`master`) ← **New Branch** ← اكتبي اسمك بالإنجليزي، مثلًا `jana`.
2. **اشتغلي على ملفاتك بس.** متعدّليش في ملف حد تاني.
3. شغّلي `Main` وجرّبي شاشتك بعد كل تعديل صغير.
4. لما تخلصي: **Commit** (Ctrl + K) ← **Commit and Push**.
5. ابعتي لـ يمن صورة للشاشة، وهي تدمج الشغل.

لو ظهر خطأ أحمر ومفهمتيهوش: صوّريه وابعتيه، متضيّعيش وقت.

## الطريقة اللي كل شاشة بتمشي عليها

كل شاشة بتتعمل من 3 حاجات:
1. **كلاس DAO:** بيكلّم الداتابيز بـ SQL (زي `BookDAO.findAll()`).
2. **كلاس Panel:** الشاشة نفسها (أزرار وحقول وجدول).
3. الزرار بيندهّ على دالة في الـ DAO.

المثال الشغال: `dao/BookDAO.java` و`ui/BooksPanel.java`. افتحيهم وانسخي الطريقة.

شكل دالة إضافة في الـ DAO:

```java
public void insert(Book b) throws SQLException {
    String sql = "INSERT INTO books (title, author, category, total_copies, available_copies) VALUES (?, ?, ?, ?, ?)";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, b.getTitle());
        ps.setString(2, b.getAuthor());
        ps.setString(3, b.getCategory());
        ps.setInt(4, b.getTotalCopies());
        ps.setInt(5, b.getAvailableCopies());
        ps.executeUpdate();
    }
}
```

علامات الاستفهام `?` بتتملى بالقيم بالترتيب. استخدميها دايمًا، ومتحطيش القيم جوه النص مباشرة.

---

## يمن 

- الداتابيز والاتصال والنافذة الرئيسية (خلصت).
- دمج شغل الكل من GitHub، وتجربة البرنامج كله، وتظبيط الشكل في الآخر.

## جيداء وبسملة (شاشة الدخول)

**الملفات:** `ui/LoginFrame.java` و`dao/UserDAO.java`

**المطلوب:**
1. في `UserDAO` اكتبي `User findByUsername(String username)` تعمل `SELECT user_id, username, password_hash, full_name FROM users WHERE username = ?` وترجّع `User` أو `null`.
2. في `LoginFrame` اعملي حقل اسم المستخدم وحقل باسورد (`JPasswordField`) وزرار **Login**.
3. عند الضغط: لو الحقول فاضية اعرضي رسالة. بعدين ندهي `findByUsername`، وتأكدي من الباسورد بـ `PasswordHasher.verify(password, user.getPasswordHash())`.
4. لو صح: `Session.start(user)` ثم افتحي `new MainFrame().setVisible(true)` و`dispose()`. لو غلط: رسالة "Wrong username or password".
5. احذفي زرار **Enter (temporary)**.

**التجربة:** `admin` / `admin123`

**بعد ما تخلصوا:** بسملة تجهّز التقرير والعرض، وتكتب قائمة اختبار (كل شاشة: ايه اللي لازم يشتغل).

## جنى (شاشة الكتب)

**الملفات:** `ui/BooksPanel.java` و`dao/BookDAO.java`

الجدول بيعرض الكتب فعلًا. ضيفي عليه:
1. حقول: العنوان، المؤلف، التصنيف، عدد النسخ.
2. زرار **Add**: يضيف كتاب (نسخ متاحة = إجمالي النسخ).
3. زرار **Update**: يعدّل الكتاب المختار من الجدول.
4. زرار **Delete**: يحذف الكتاب المختار بعد تأكيد (`JOptionPane.showConfirmDialog`).
5. التحقق: العنوان والمؤلف مش فاضيين، وعدد النسخ رقم صحيح >= 0.
6. لو الكتاب مستعار قبل كده الحذف هيفشل (مفتاح خارجي)، اعرضي رسالة واضحة بدل الخطأ.

في `BookDAO` ضيفي: `insert` و`update` و`delete(int bookId)`. بعد أي عملية نادي `loadBooks()` لتحديث الجدول.

## منة (شاشة الأعضاء)

**الملفات:** `ui/MembersPanel.java` و`dao/MemberDAO.java`

نفس فكرة الكتب بالظبط، على جدول `members`:
1. في `MemberDAO`: `findAll` و`insert` و`update` و`delete`.
2. في `MembersPanel`: جدول (ID، الاسم، التليفون، الإيميل، تاريخ الانضمام) + حقول + أزرار Add / Update / Delete.
3. التحقق: الاسم مش فاضي، والتليفون أرقام (11 رقم).
4. الإيميل اختياري.
5. لو العضو عنده استعارات الحذف هيفشل، اعرضي رسالة واضحة.

ابدئي بنسخ `BooksPanel` و`BookDAO` وغيّري الأسماء والأعمدة.

## چود (شاشة البحث)

**الملفات:** `ui/SearchPanel.java` وملف جديد `dao/SearchDAO.java`

1. في `SearchDAO` اكتبي `List<Book> search(String field, String text)`: ابحثي بـ `LIKE ?` والقيمة `"%" + text + "%"`. `field` يكون واحد من: `title` أو `author` أو `category`. اختاري اسم العمود من `if` أو `switch`، ومتحطيش اللي كتبه المستخدم في الـ SQL مباشرة.
2. في `SearchPanel`: حقل نص + قائمة منسدلة `JComboBox` (Title / Author / Category) + زرار **Search** + جدول للنتائج.
3. اعرضي كمان عمود "Available" عشان نعرف الكتاب متاح ولا لأ.
4. لو مفيش نتائج اكتبي رسالة "No books found".

## نور (شاشة الاستعارة)

**الملفات:** `ui/BorrowPanel.java` و`dao/LoanDAO.java`

1. في `LoanDAO` اكتبي:
   - `List<Book> findAvailableBooks()` (الكتب اللي `available_copies > 0`).
   - `List<Member> findMembers()`.
   - `void borrow(int bookId, int memberId, int days)`.
2. دالة `borrow` لازم تعمل الحاجتين مع بعض في **Transaction**:
   - تضيف سطر في `loans` (`borrow_date` النهارده، `due_date` النهارده + `days`).
   - تنقّص `available_copies` بواحد.
   
   ابدئي بـ `con.setAutoCommit(false)`، وبعدين `con.commit()`، ولو حصل خطأ `con.rollback()`.
3. في `BorrowPanel`: قائمة كتب متاحة + قائمة أعضاء + عدد الأيام (14 افتراضي) + زرار **Borrow**.
4. بعد الاستعارة اعرضي رسالة نجاح وحدّثي قائمة الكتب.

## ساره (شاشة الإرجاع)

**الملفات:** `ui/ReturnPanel.java` وملف جديد `dao/ReturnDAO.java`

1. في `ReturnDAO` اكتبي:
   - `findActiveLoans()`: الاستعارات اللي `return_date IS NULL` مع اسم العضو وعنوان الكتاب (`JOIN` مع `members` و`books`).
   - `returnLoan(int loanId)`: تحط `return_date = CURDATE()` وتزوّد `available_copies` بواحد، **الاتنين مع بعض في Transaction**.
2. في `ReturnPanel`: جدول (رقم الاستعارة، العضو، الكتاب، تاريخ الاستعارة، تاريخ الاستحقاق) + زرار **Return selected**.
3. **الكتب المتأخرة:** لو `due_date` فات النهارده، لوّني الصف بالأحمر أو اكتبي "LATE" في عمود، وضيفي عدد أيام التأخير.
4. بعد الإرجاع حدّثي الجدول.

تحتاجي بيانات تجربة: اطلبي من نور ترفع الاستعارة بدري، أو ضيفي استعارة يدويًا بـ SQL في Workbench:
```sql
INSERT INTO loans (book_id, member_id, borrow_date, due_date) VALUES (1, 1, CURDATE() - INTERVAL 20 DAY, CURDATE() - INTERVAL 6 DAY);
UPDATE books SET available_copies = available_copies - 1 WHERE book_id = 1;
```
