<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Нова книга в каталозі</title>
</head>
<body style="font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; line-height: 1.6; color: #1e293b; background-color: #eef2f6; padding: 24px;">
    <div style="max-width: 600px; margin: 0 auto; background: #ffffff; border-radius: 12px; padding: 30px; border: 1px solid #cbd5e1; box-shadow: 0 4px 12px rgba(15, 23, 42, 0.06);">
        
        <!-- Логотип застосунку з GitHub -->
        <div style="text-align: center;">
            <img src="https://raw.githubusercontent.com/VladPiatachenko/MPF_Labs/lab7-freemaker/web/src/main/resources/static/img/logo.png"
                 style="width: 150px; margin-bottom: 24px; border-radius: 6px;" alt="BookApp">
        </div>

        <!-- Стилізована панель повідомлення -->
        <div style="background-color: #eef2ff; border-left: 5px solid #4f46e5; border-radius: 0 8px 8px 0; padding: 16px 18px; margin-bottom: 22px;">
            <h3 style="margin: 0; color: #3730a3; font-size: 18px; letter-spacing: 0.2px;">Нова книга додана до каталогу</h3>
        </div>

        <p style="margin: 10px 0; color: #334155;">Назва: <b style="color: #0f172a;">${title}</b></p>
        <p style="margin: 10px 0; color: #334155;">Автор: <b style="color: #0f172a;">${author}</b></p>
        <p style="margin: 10px 0; color: #334155;">Рік: <b style="color: #0f172a;">${year?c}</b></p>

        <!-- Очищаємо від нецифрових символів (пробілів) перед перевіркою -->
        <#assign yearClean = (year?string)?replace("[^0-9]", "", "r")>
        <#if yearClean?has_content && yearClean?number < 2000>
            <p style="color: #9f1239; background-color: #fff1f2; padding: 12px 14px; border: 1px solid #fecdd3; border-left: 4px solid #e11d48; border-radius: 6px; margin: 16px 0;">
                <b>Раритетне видання!</b>
            </p>
        </#if>

        <p style="margin: 10px 0; color: #334155;">Дата додавання: <b style="color: #0f172a;">${added?string("yyyy-MM-dd HH:mm")}</b></p>

        <!-- Кастомний футер -->
        <div style="margin-top: 32px; padding-top: 16px; border-top: 1px solid #e2e8f0; text-align: center; font-size: 12px; color: #64748b;">
            <p style="margin: 0;">BookApp &copy; 2026</p>
        </div>
    </div>
</body>
</html>