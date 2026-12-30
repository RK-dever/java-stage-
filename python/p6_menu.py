def print_menu():
    print("1 神秘语言")
    print("0 退出")

while True:
    print_menu()
    choice = int(input("请输入代码："))
    if choice == 1 :
        print("恭喜你选择了1")
        print()
    elif choice == 0 :
        break
        print()
    else:
        print("输入代码有误")
        print()