def check_age(age):
    if age >=18:
        return "已成年"
    return "未成年"

result = check_age(int(input("请输入年龄：")))
print(result)