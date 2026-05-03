import random

masters = [1, 7, 12, 17, 22, 27]

clazz_names = ['Java1班', 'Java2班', '前端1班', '前端2班', '大数据1班', '人工智能1班']
subjects = [1, 1, 2, 2, 3, 4]
rooms = ['101', '102', '201', '202', '301', '302']

sql_lines = ['USE tilas;', '']
sql_lines.append('DELETE FROM student;')
sql_lines.append('DELETE FROM clazz;')
sql_lines.append('')

for i, name in enumerate(clazz_names, 1):
    begin = f"202{random.randint(3,5)}-0{random.randint(1,3)}-{random.randint(10,28):02d}"
    end = f"202{random.randint(6,8)}-0{random.randint(6,9)}-{random.randint(10,28):02d}"
    room = rooms[i-1]
    master = random.choice(masters)
    subject = subjects[i-1]
    sql_lines.append(f"INSERT INTO clazz(id,name,beginDate,endDate,room,master_id,subject,create_time,update_time) VALUES({i},'{name}','{begin}','{end}','{room}',{master},{subject},NOW(),NOW());")

sql_lines.append('')

surnames = ['赵','钱','孙','李','周','吴','郑','王','冯','陈','褚','卫','蒋','沈','韩','杨','朱','秦','尤','许','何','吕','施','张','孔','曹','严','华','金','魏','陶','姜','戚','谢','邹','喻','柏','水','窦','章','云','苏','潘','葛','奚','范','彭','郎','鲁','韦','昌','马','苗','凤','花','方','俞','任','袁','柳','酆','鲍','史','唐','费','廉','岑','薛','雷','贺','倪','汤','滕','殷','罗','毕','郝','邬','安','常','乐','于','时','傅','皮','卞','齐','康','伍','余','元','卜','顾','孟','平','黄','和','穆','萧','尹']
given = ['伟','芳','娜','敏','静','丽','强','磊','军','洋','勇','艳','杰','娟','涛','明','超','秀','霞','平','刚','桂','英','华','建','文','辉','玲','波','鹏','飞','凯','宇','欣','雨','雪','晨','阳','龙','慧','峰','志','强','丽','敏','静','秀','娟','英','华','明','超','磊','军','洋','勇','艳','杰','涛','文','辉','玲','波','鹏','飞','凯','宇','欣','雨','雪','晨','阳','龙','慧','峰','志']

student_names = []
for s in surnames:
    for g1 in given:
        if random.random() < 0.6:
            student_names.append(s + g1)
        else:
            student_names.append(s + g1 + random.choice(given))

student_names = list(set(student_names))
random.shuffle(student_names)

addresses = ['北京市海淀区', '上海市浦东新区', '广州市天河区', '深圳市南山区', '杭州市西湖区', '南京市鼓楼区', '成都市武侯区', '武汉市洪山区', '西安市雁塔区', '重庆市渝中区']
degrees = [1, 2, 3, 4]

used_nos = set()
used_phones = set()
used_idcards = set()
used_addresses = set()

student_id = 1
name_idx = 0
for class_id in range(1, 7):
    num_students = random.randint(5, 12)
    for _ in range(num_students):
        name = student_names[name_idx]
        name_idx += 1

        while True:
            no = f"2025{random.randint(1000, 9999):04d}"
            if no not in used_nos:
                used_nos.add(no)
                break

        gender = random.choice([1, 2])

        while True:
            phone = f"13{random.choice([3,5,7,8,9])}{random.randint(100000000, 999999999)}"
            if phone not in used_phones:
                used_phones.add(phone)
                break

        degree = random.choice(degrees)

        while True:
            id_card = f"{random.randint(110101, 500000)}{random.randint(19950101, 20050501)}{random.randint(1000, 9999):04d}"
            if id_card not in used_idcards:
                used_idcards.add(id_card)
                break

        is_college = random.choice([0, 1])

        while True:
            address = f"{random.choice(addresses)}{random.randint(1, 99)}号"
            if address not in used_addresses:
                used_addresses.add(address)
                break

        graduate_date = f"202{random.randint(6, 9)}-{random.randint(1, 12):02d}-{random.randint(10, 28):02d}"
        violation_count = random.randint(0, 3)
        violation_score = violation_count * random.randint(1, 5)

        sql_lines.append(f"INSERT INTO student(id,name,no,gender,phone,degree,id_card,is_college,address,class_id,graduate_date,violation_count,violation_score,create_time,update_time) VALUES({student_id},'{name}','{no}',{gender},'{phone}',{degree},'{id_card}',{is_college},'{address}',{class_id},'{graduate_date}',{violation_count},{violation_score},NOW(),NOW());")

        student_id += 1

with open('D:/javaweb_yuban/clazz_student_data.sql', 'w', encoding='utf-8') as f:
    f.write('\n'.join(sql_lines))

print(f'Generated {student_id - 1} students across 6 classes')
