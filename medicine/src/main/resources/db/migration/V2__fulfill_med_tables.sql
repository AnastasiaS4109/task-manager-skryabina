insert into taskmanager.hospital (name, city) values ('Многофункциональная клиника №1 Мск', 'Москва');
insert into taskmanager.hospital (name, city) values ('Многофункциональная клиника №2 Мск', 'Москва');
insert into taskmanager.hospital (name, city) values ('Многофункциональная клиника №3 Мск', 'Москва');
insert into taskmanager.hospital (name, city) values ('Многофункциональная клиника №1 СПб', 'Санкт-Петербург');
insert into taskmanager.hospital (name, city) values ('Многофункциональная клиника №2 СПб', 'Санкт-Петербург');
insert into taskmanager.hospital (name, city) values ('Многофункциональная клиника №3 СПб', 'Санкт-Петербург');
insert into taskmanager.hospital (name, city) values ('Многофункциональная клиника №1 НН', 'Нижний Новгород');
insert into taskmanager.hospital (name, city) values ('Многофункциональная клиника №2 НН', 'Нижний Новгород');
insert into taskmanager.hospital (name, city) values ('Многофункциональная клиника №1 Смр', 'Самара');
insert into taskmanager.hospital (name, city) values ('Многофункциональная клиника №2 Смр', 'Самара');



insert into taskmanager.medical_department ( name, service,key_words) values ('Терапевтическое', 'Консультация',ARRAY['Температура,кашель,головные боли,боль в горле,нет аппетита','болит желудок','боли в сердце', 'высокое давление','']);
insert into taskmanager.medical_department ( name, service,key_words) values ('Хирургическое отделение 1', 'Консультация',ARRAY['уплотнения на теле,липома', 'урология', 'кардиология', '','' ]);
insert into taskmanager.medical_department ( name, service,key_words) values ('Хирургическое отделение 2', 'Операция',ARRAY['тробэктомия','протезирование клапанов сердца','хирургическое удаление камней из почек', '','']);
insert into taskmanager.medical_department ( name, service, key_words) values ('Эндокринологическое отделение', 'Консультация',ARRAY['заболевания щитовидной железы','гормональные нарушения','гипоплазия надпочечников', '','']);
insert into taskmanager.medical_department ( name, service,key_words) values ('Гинекологическое отделение', 'Консультация',ARRAY['эктопия шейки матки','маловодие при беременности','киста яичника', '','']);
insert into taskmanager.medical_department ( name, service,key_words) values ('Офтальмологическое отделение', 'Консультация',ARRAY['заболевания сетчатки','отслойка сетчатки','глаукома','ишемическая нейропатия', '']);
insert into taskmanager.medical_department ( name, service,key_words) values ('Педиатрическое отделение', 'Консультация',ARRAY['ветрянка','Цитомегаловирусная инфекция (ЦМВ)','носовые кровотечения', '','']);
insert into taskmanager.medical_department ( name, service,key_words) values ('Неотложная помощь', 'Консультация',ARRAY['повреждения мягких тканеней,переломы','раны,кровотечения','черепно-мозговая травма', '','']);
insert into taskmanager.medical_department ( name, service,key_words) values ('Инвалиды и пенсионеры', 'Консультация',ARRAY['','','','','']);
insert into taskmanager.doctor ( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (1,1, 'Горчакова','Юлия','Николаевна', 'Врач', 'Терапевт',25);
insert into taskmanager.doctor ( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (1,2, 'Белозерова','Елена','Петровна','Врач','Хирург', 28);
insert into taskmanager.doctor ( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (1,3, 'Рымникский','Петр','Иванович','Врач','Хируг', 29);
insert into taskmanager.doctor ( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (2,4, 'Воронов','Иван','Яковлевич','Врач','Эндокринолог', 26);
insert into taskmanager.doctor ( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (2,5, 'Магницкая','Елизавета','Яковлевна','Врач', 'Гинеколог',27);
insert into taskmanager.doctor ( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (2,6, 'Воронов','Иван','Яковлевич','Врач','Офтальмолог', 29);
insert into taskmanager.doctor ( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (3,7, 'Магницкая','Елизавета','Яковлевна','Врач','Педиатр', 30);
insert into taskmanager.doctor ( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (3,8, 'Бесстужева','Софья','Романовна','Врач','Врач неотложной помощи', 27);

insert into taskmanager.doctor ( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (4,1, 'Орлова','Екатерина','Владимировна','Врач','Терапевт', 28);
insert into taskmanager.doctor ( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (4,2, 'Маликов','Дмитрий','Степанович','Врач','Хирург', 29);
insert into taskmanager.doctor ( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (5,3, 'Араменская','Инна','Валерьевна','Врач','Хирург', 226);
insert into taskmanager.doctor ( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (5,4, 'Рачеева','Ольга','Ивановна','Врач', 'Эндокринолог',24);
insert into taskmanager.doctor ( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (5,5, 'Селиверстов','Алексей','Георгиевич','Врач', 'Гинеколог',23);
insert into taskmanager.doctor ( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (6,6, 'Аипов','Федор','Ленидович','Врач', 'Офтальмолог',27);
insert into taskmanager.doctor ( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (6,7, 'Воложин','Павел','Константинович','Врач','Педиатр', 28);


insert into taskmanager.doctor ( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (7,8, 'Амосов','Виктор','Георгиевич','Врач', 'Врач неотложной помощи',24);
insert into taskmanager.doctor( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (7,1, 'Валуева','Анастасия','Геннадьевна','Врач', 'Терапевт',29);
insert into taskmanager.doctor ( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (8,2, 'Волчков','Анатолий','Юрьвич','Врач','Хирург', 30);
insert into taskmanager.doctor ( hospital_id, medical_department_id,surname, name, middle_name,position, special_position, rating) values (8,3, 'Елагина','Анна','Юрьвна','Врач', 'Хирург',27);


insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (39,'','Здравствуйте!Что у Вас за вопрос?' );
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (40,'Controller&Service&Dao&Entity|CRUD','Entity, Controller, Service,Dao - бизнес слои Hibernate для взаимодейсвия вэб-клиента и базы данных. CRUD-операции' );
insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (41,'(Controller&Service&Dao&Entity&(Возможность&((сокращения&кода)|оптимизации)))|CRUD','Возможность сокращения кода в реализации бизнес-слоев Hibernate' );
insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (42,'GET|POST|PUT|DELETE|Endpoint|REST','REST Api.Http-методы: GET, POST, PUT, DELETE, Endpoint' );
insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (43,'(способы&тестирован&REST)|Rest|Api','Способы тестирования Http-методов REST Api ?' );
insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (44,'(распростаняют&классы&слоя&нижестоящего&слоя)|CRUD','Распростаняют ли классы и интерфейсы вышестояшщего бизнес-слоя интерфейсы и классы нижестоящего бизнес слоя? Например, распростаняет ли интерфейс EmployeeService интерфейс EmployeeDao и EmployeeServiceImpl интерфейс EmployeeDaoImpl? ' );

insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (45,'','Стандартная реализация JPA - в каждом из четрех бизнес-слоев интерфейс и его имплементация. При использовании интерфейса JpaRepository/CrudRepository в Dao-слое достаточно только интерфейса-наследника' );
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (46,'','GET — получение данных.POST — создание нового ресурса.PUT — полное обновление существующего ресурса.DELETE — удаление ресурса.Endpoint (эндпоинт). Это адрес, к которому вы обращаетесь из вэб-клиента к Контроллеру.' );
insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (47,'','Postman — популярный инструмент с графическим интерфейсом, позволяет создавать коллекции запросов, писать скрипты на JavaScript для автоматизации, генерировать документацию.' );
insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (48,'','Нет. Последующий бизнес-слои содержат лишь бин предыдущего бизнес-слоя: например, Controller содержит бин Service.' );
insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (49,'','Controller получает HTTP-запрос с данными (имя, email), валидирует их и вызывает UserService для создания пользователя." +
                " UserService - содержит бизнес-логику, использует UserDAO для обращения к БД.\n" +
                "UserDAO выполняет CRUD-операции непосредственно  к БД.\n" +
                "UserService возвращает результат операции.\n" +
                "Controller возвращает пользователю результат CRUD-операций. ' );



insert into taskmanager.invalid ( id, surname,name, middle_name, snils, date_of_birth, address,  disablement_group ) values (1,'Мельников','Федор','Петрович', 809765,'1988-09-08','Адрес8', 'Инвалид',2);
insert into taskmanager.retiree ( id, surname,name, middle_name, snils, date_of_birth, address  ) values (1,'Соколова','Ольга','Павловна', 8078906,'1941-06-24','Адрес9', 'Пенсионер >78');
insert into taskmanager.normal( id, surname,name, middle_name, snils, date_of_birth, address ) values (1,'Петров','Олег','Дмитриевич', 5674336,'1941-04-06','Адрес4','Пациент');
insert into taskmanager.appointment( id, doctor_id, patient_id, appointment_date, appointment_time, discussion_id ) values (1,1,null,'2026-07-04','[07:00,07:15]',null);

insert into taskmanager.discussion_llm (parent_id, id, child_id) values (-1, 39,40);
insert into taskmanager.discussion_llm (parent_id, id, child_id) values(-1,39,41);
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (-1,39,42);
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (-1,39,43);
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (-1, 39,44);
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (39,40,45);
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (39,41,46);
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (39,42,47);
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (39,43,48);
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (39,44,49);