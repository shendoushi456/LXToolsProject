/// 当前产品的广告接入参数，是新增或修改应用配置的唯一位置。
///
/// 由广告包的 info_switch_utils.dart 迁来，包名、文件名与函数名沿用原名。
///
/// 每个产品对应一个 app 工程，本文件随产品整体替换，广告库不保存任何参数。
/// - host、appid、ssk：V2 配置与统计接口的主机名、应用编号和密钥；
/// - gmAppid：穿山甲融合 SDK 的应用编号；
/// - umId：友盟统计的应用 key。
///
/// 参数只能写在 Flutter 层，不能迁到 Java 或 Gradle 层，否则会以常量形式出现在
/// 安装包中。混淆工具把本包的全部文件视为凭据文件，字符串必须是普通字面量，
/// 不能写成 const，否则不会进入编码计划。
Map<String, String> switchInfo() => {
  'host': 'api.zaosuancuo.cn',
  'appid': 'f72ab117a98cc0bdad71b3f957b53128',
  'ssk': '681c43129e3bae6bae26b03cf78d751a4e2c048836ae7237c3507da581b1fc29',
  'gmAppid': '5865818',
  'umId': '6a7fc727e87a8d65f0b81506',
};
