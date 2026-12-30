name = input("请输入名字：")
age = int(input("请输入年龄："))
print("你好", name, "年龄", age)

if age >= 18:
    print("成年")
else:
    print("未成年")

for i in range(3):
    print("第", i + 1, "次")