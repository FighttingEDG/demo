@Entry
@Component
struct Index {
  @State message: string = 'Hello World';

  build() {
    Column() {
      Text('小说简介').width('100%')
      Row() {
        Text('都市').width(50).fontColor('#df3c50')
        Text('生活').width(50)
        Text('情感').width(50)
        Text('男频').width(50)
      }.width('100%')

      Row() {
        Text('dsjkjsdk教大家的啦杜拉斯说的啊三点进空间看得见啊大哭啊经典款大家手机卡到家点进垃圾堆俩件拉丝恋爱的酒拉丝点链接啊巨大')
          .lineHeight(30)
          .textOverflow({ overflow: TextOverflow.Ellipsis }).maxLines(2) // 最大一行就显示省略号
      }.width('100%')

      Row() {
        Image($r('app.media.img')).width(100)
      }.width('100%')

      Column({ space: 10 }) {
        TextInput({
          placeholder: '请输入账号：'
        })
        TextInput({
          placeholder: '请输入密码：'
        }).type(InputType.Password)
        Button('登陆')
      }
      .width('100%')

      Row() {
        Text('边框')
          .width(60)
          .height(60)
          .margin({
            left: 30
          })
          .border({
            width: {
              left: 1,
              top: 2
            },
            color: {
              left: Color.Red,
              top: Color.Blue
            },
            style: {
              left: BorderStyle.Dashed,
              top: BorderStyle.Solid
            }
          })
      }.width('100%')

      Row() {
        Text('圆角')
      }.width(200).height(200).backgroundColor(Color.Red).borderRadius(8)
      .backgroundImage($r('app.media.img'),ImageRepeat.XY)
    }
    .height('100%')
    .width('100%')
  }
}