use smart_mirror_chat;

drop table if exists chat;
drop table if exists user_chat;
drop table if exists ai_chat;

create table if not exists user_chat(
	user_chat_id int PRIMARY key auto_increment,
	question text not null,
	chat_datetime datetime not null
);

create table if not exists ai_chat(
	ai_chat_id int PRIMARY key auto_increment,
	response text not null,
	chat_datetime datetime not null
);

create table if not exists chat(
	chat_id int primary key auto_increment,
	user_chat_id int not null,
	ai_chat_id int not null,
	constraint fk_user_chat_user_chat
	foreign key (user_chat_id)
	references user_chat(user_chat_id),
	constraint fk_ai_chat_ai_chat
	foreign key (ai_chat_id)
	references ai_chat(ai_chat_id)
);