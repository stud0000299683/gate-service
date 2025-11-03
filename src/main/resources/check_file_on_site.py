import requests
from datetime import datetime, timedelta, timezone
from classes.class_Monitoring import Monitoring
from classes.defines import chat_id

monitoring = Monitoring(chat_id)

url = 'https://zolla.com/upload/iplm/xml/goods.xml'
#response = requests.head(url)
#
#if 'Last-Modified' in response.headers:
#    last_modified_str = response.headers['Last-Modified']
#    last_modified_date = datetime.strptime(last_modified_str, '%a, %d %b %Y %H:%M:%S GMT')
#    current_date = datetime.utcnow()
#    time_difference = abs((current_date - last_modified_date).total_seconds())
#    if time_difference > 86400:
#        print(last_modified_date)
#        # formated_date=last_modified_str.strftime('%Y-%m-%d %H:%M:%S')
#        monitoring.sent_to_tg(f'ZOLLA Check goods file is old{last_modified_date}')
#    else:
#        monitoring.sent_to_tg('ZOLLA Check goods file Ok')
#else:
#    monitoring.sent_to_tg('No Last-Modified header found')

try:
    response = requests.head(url, timeout=10)
    response.raise_for_status()
    
    if 'Last-Modified' in response.headers:
        last_modified_str = response.headers['Last-Modified']
        last_modified_date = datetime.strptime(last_modified_str, '%a, %d %b %Y %H:%M:%S GMT')
        last_modified_date = last_modified_date.replace(tzinfo=timezone.utc)
        current_date = datetime.now(timezone.utc)
        
        time_difference = (current_date - last_modified_date).total_seconds()
        
        if time_difference > 86400:  # 24 часа
            formatted_date = last_modified_date.strftime('%Y-%m-%d %H:%M:%S UTC')
            monitoring.sent_to_tg(f'ZOLLA: Файл устарел ({formatted_date})')
        else:
            monitoring.sent_to_tg('ZOLLA: Файл актуален')
    else:
        monitoring.sent_to_tg('ZOLLA: Заголовок Last-Modified отсутствует')
        
except requests.exceptions.RequestException as e:
    monitoring.sent_to_tg(f'ZOLLA: Ошибка запроса - {str(e)}')