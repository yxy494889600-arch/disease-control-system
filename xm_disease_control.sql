/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80013
 Source Host           : localhost:3306
 Source Schema         : xm_disease_control

 Target Server Type    : MySQL
 Target Server Version : 80013
 File Encoding         : 65001

 Date: 31/10/2024 19:24:58
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for admin
-- ----------------------------
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '账号',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '密码',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '姓名',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '头像',
  `role` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '角色',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电话',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '邮箱',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '管理员表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of admin
-- ----------------------------
INSERT INTO `admin` VALUES (1, 'admin', 'admin', '管理员', 'http://localhost:9090/files/download/1721114905635-柴犬.jpeg', 'ADMIN', '18899990011', 'admin2@xm.com');

-- ----------------------------
-- Table structure for community
-- ----------------------------
DROP TABLE IF EXISTS `community`;
CREATE TABLE `community`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '社区名称',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '社区地址',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '社区状态',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '社区信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of community
-- ----------------------------
INSERT INTO `community` VALUES (1, '书香门第', '合肥市政务中心书香门第', '正常');
INSERT INTO `community` VALUES (2, '悦城雅居', '合肥市政务中心悦城雅居', '正常');
INSERT INTO `community` VALUES (3, '雅韵花园', '合肥市肥东县裕安街道雅韵花园', '正常');
INSERT INTO `community` VALUES (4, '爱情公寓', '合肥市蜀山区鼓楼街道爱情公寓', '正常');
INSERT INTO `community` VALUES (5, '明月花园', '合肥市蜀山区明月花园', '封禁');

-- ----------------------------
-- Table structure for disease_risk
-- ----------------------------
DROP TABLE IF EXISTS `disease_risk`;
CREATE TABLE `disease_risk`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` int(10) NULL DEFAULT NULL COMMENT '用户ID',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '上报内容',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '风险地址',
  `time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '报备时间',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审批状态',
  `check_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审批人',
  `check_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审批时间',
  `note` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '审批说明',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '风险上报表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of disease_risk
-- ----------------------------
INSERT INTO `disease_risk` VALUES (1, 1, '有人偷偷出去，不上报', '合肥市蜀山区明月花园102栋1403室', '2024-10-30 21:06:23', '已处理', 'admin', '2024-10-30 21:13:24', '已重点监视');
INSERT INTO `disease_risk` VALUES (2, 1, '发现在我们小区有一家人好像得了流感，但是一直没有上报', '合肥市蜀山区明月花园102栋304室', '2024-10-30 21:19:50', '待处理', NULL, NULL, NULL);

-- ----------------------------
-- Table structure for feedback
-- ----------------------------
DROP TABLE IF EXISTS `feedback`;
CREATE TABLE `feedback`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` int(10) NULL DEFAULT NULL COMMENT '用户ID',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '反馈内容',
  `time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '反馈时间',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '反馈状态',
  `apply_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '回复人',
  `apply_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '回复内容',
  `apply_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '回复时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户反馈表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of feedback
-- ----------------------------
INSERT INTO `feedback` VALUES (1, 1, '这个系统太棒啦！我太喜欢啦！', '2024-10-31 16:18:29', '已回复', 'admin', '感谢支持！', '2024-10-31 17:02:18');
INSERT INTO `feedback` VALUES (5, 1, '武哥真的强，如果满分100分的话，我给他82分，因为剩下的18分我必须要以666的形式给出！！', '2024-10-31 16:45:23', '已回复', 'admin', '你是真的很骚气！我只服你', '2024-10-31 17:03:34');

-- ----------------------------
-- Table structure for health_clock
-- ----------------------------
DROP TABLE IF EXISTS `health_clock`;
CREATE TABLE `health_clock`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` int(10) NULL DEFAULT NULL COMMENT '用户ID',
  `time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '打卡时间',
  `day` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '打卡日期',
  `temperature` double(10, 1) NULL DEFAULT NULL COMMENT '体温',
  `status_id` int(10) NULL DEFAULT NULL COMMENT '健康状态ID',
  `note` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '外出说明',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '打卡记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of health_clock
-- ----------------------------
INSERT INTO `health_clock` VALUES (2, 1, '2024-10-30 17:11:41', '2024-10-30', 36.5, 4, '无');
INSERT INTO `health_clock` VALUES (3, 2, '2024-10-30 17:41:28', '2024-10-30', 36.5, 4, '无');
INSERT INTO `health_clock` VALUES (4, 1, '2024-10-31 17:30:01', '2024-10-31', 36.5, 4, '无');

-- ----------------------------
-- Table structure for health_promotion
-- ----------------------------
DROP TABLE IF EXISTS `health_promotion`;
CREATE TABLE `health_promotion`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '标题',
  `img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '封面',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '内容',
  `time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '发布时间',
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '发布人',
  `num` int(10) NULL DEFAULT 0 COMMENT '浏览量',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '健康宣传表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of health_promotion
-- ----------------------------
INSERT INTO `health_promotion` VALUES (1, '小孩发烧了该怎么办？', 'http://localhost:9090/files/download/1730296024254-1720768003600-小孩发烧了该怎么办.jpg', '<h4 style=\"text-align: start;\">一、了解发烧</h4><p style=\"text-align: start; line-height: 1.5;\">发烧是儿童身体对病毒、细菌感染的一种正常防御反应，通常定义为体温超过38°C（100.4°F）。轻微的发烧有助于身体抵抗疾病，但如果体温过高或持续时间较长，则需要关注。</p><p style=\"text-align: center;\"><img src=\"http://49.234.52.28:9091/files/download/1720768012792-小孩发烧了该怎么办.jpg\" alt=\"\" data-href=\"\" style=\"width: 427.00px;height: 310.78px;\"></p><h4 style=\"text-align: start;\">二、监测体温</h4><ul><li style=\"text-align: start;\">使用数字体温计测量孩子的体温。耳温枪或额温枪可以快速得到结果，但腋下温度测量更为准确。</li><li style=\"text-align: start;\">记录体温的变化，以便向医生报告。</li></ul><h4 style=\"text-align: start;\">三、保持冷静</h4><ul><li style=\"text-align: start;\">首先不要惊慌，保持冷静，观察孩子的一般状况，是否伴有其他症状如咳嗽、呕吐、皮疹等。</li></ul><h4 style=\"text-align: start;\">四、物理降温</h4><ul><li style=\"text-align: start;\">给孩子穿轻薄的衣服，不要过度包裹。</li><li style=\"text-align: start;\">使用温水擦浴，而不是冷水，以避免引起寒战，增加体温。</li><li style=\"text-align: start;\">保持室内空气流通，但避免直接吹风。</li></ul><h4 style=\"text-align: start;\">五、补充水分</h4><ul><li style=\"text-align: start;\">鼓励孩子多喝水，如白开水、果汁或电解质饮料，以防脱水。</li></ul><h4 style=\"text-align: start;\">六、休息充足</h4><ul><li style=\"text-align: start;\">确保孩子有足够的休息，睡眠有助于身体恢复。</li></ul><h4 style=\"text-align: start;\">七、药物治疗</h4><ul><li style=\"text-align: start;\">如果孩子感到不适，可以根据医生的建议使用儿童退烧药，如布洛芬或对乙酰氨基酚（扑热息痛）。注意遵循正确的剂量指导。</li><li style=\"text-align: start;\">不要给16岁以下的孩子服用阿司匹林，因其与雷氏综合症有关联。</li></ul><h4 style=\"text-align: start;\">八、就医指南</h4><ul><li style=\"text-align: start;\">如果孩子年龄小于3个月且体温超过38°C，应立即就医。</li><li style=\"text-align: start;\">对于3个月以上的孩子，如果体温超过39°C或持续超过3天，或者出现呼吸困难、嗜睡、抽搐、持续呕吐等症状，应及时就医。</li></ul><h4 style=\"text-align: start;\">九、预防措施</h4><ul><li style=\"text-align: start;\">教育孩子勤洗手，保持良好的个人卫生习惯。</li><li style=\"text-align: start;\">避免接触生病的人，特别是在流感季节。</li><li style=\"text-align: start;\">确保孩子完成疫苗接种计划。</li></ul><h4 style=\"text-align: start;\">十、心理支持</h4><ul><li style=\"text-align: start;\">给予孩子足够的关爱和安慰，让他们感受到安全和被照顾。</li></ul><p style=\"text-align: start; line-height: 1.5;\">处理小孩发烧时，家长需要细心观察，合理判断何时需要寻求专业医疗帮助。记住，每个孩子的情况都可能有所不同，因此在处理过程中应根据实际情况灵活调整，并在必要时咨询医生。保持冷静和理性，是帮助孩子顺利度过发烧期的关键。</p>', '2024-10-30 21:47:15', 'admin', 5);
INSERT INTO `health_promotion` VALUES (2, '如何接种疫苗', 'http://localhost:9090/files/download/1730296926175-1720683862164-如何接种疫苗.jpeg', '<p style=\"text-align: start; line-height: 1.5;\">疫苗接种是预防多种传染病最有效的方法之一，它不仅保护个体免受疾病的侵袭，还能在社区内形成群体免疫，保护那些因各种原因不能接种疫苗的人。以下是关于如何正确接种疫苗的一些建议：</p><h4 style=\"text-align: start;\">1. 确定接种计划</h4><ul><li style=\"text-align: start;\"><strong>了解所需疫苗</strong>：根据你的年龄、健康状况和旅行计划，确定你需要接种哪些疫苗。儿童和成人的疫苗计划有所不同，旅行到特定地区可能还需要额外的疫苗。</li><li style=\"text-align: start;\"><strong>咨询医生</strong>：与家庭医生或公共卫生部门联系，获取专业意见，制定个人化的疫苗接种计划。</li></ul><h4 style=\"text-align: start;\">2. 准备接种</h4><ul><li style=\"text-align: start;\"><strong>了解疫苗信息</strong>：研究每种疫苗的作用机制、副作用和禁忌症。了解接种后可能出现的正常反应，如轻微疼痛、红肿或低热。</li><li style=\"text-align: start;\"><strong>检查健康状况</strong>：确保在接种前身体状况良好。如果有发热、严重过敏史或其他健康问题，应告知医疗人员。</li></ul><h4 style=\"text-align: start;\">3. 预约接种</h4><ul><li style=\"text-align: start;\"><strong>预约时间</strong>：提前与诊所或医院预约疫苗接种时间，避免等待或错过接种窗口期。</li><li style=\"text-align: start;\"><strong>携带证件</strong>：带上身份证、医保卡和之前的疫苗接种记录，以便医护人员查阅和更新。</li></ul><h4 style=\"text-align: start;\">4. 接种过程</h4><ul><li style=\"text-align: start;\"><strong>穿着方便</strong>：穿宽松衣物，便于露出接种部位（通常是上臂）。</li><li style=\"text-align: start;\"><strong>保持冷静</strong>：深呼吸，放松肌肉，有助于减少接种时的不适感。</li></ul><h4 style=\"text-align: start;\">5. 接种后注意事项</h4><ul><li style=\"text-align: start;\"><strong>观察反应</strong>：接种后留观15至30分钟，以防立即的不良反应。</li><li style=\"text-align: start;\"><strong>处理局部反应</strong>：如果接种部位出现轻微红肿或疼痛，可以用冷敷缓解。如果疼痛持续，可以咨询医生是否需要服用非处方止痛药。</li><li style=\"text-align: start;\"><strong>记录接种信息</strong>：更新疫苗接种记录，包括疫苗类型、批号和接种日期。</li><li style=\"text-align: start;\"><strong>留意全身反应</strong>：少数情况下，可能会出现发热、乏力等全身反应，一般在几天内自行消退。如果症状严重或持续不退，请及时就医。</li></ul><h4 style=\"text-align: start;\">6. 跟进加强针</h4><ul><li style=\"text-align: start;\"><strong>遵循推荐时间表</strong>：一些疫苗需要多次接种才能达到最佳效果，确保按照医生的建议接受所有剂量。</li></ul><h4 style=\"text-align: start;\">7. 保持健康生活方式</h4><ul><li style=\"text-align: start;\"><strong>增强免疫力</strong>：均衡饮食、规律锻炼、充足睡眠和避免过度压力，有助于提升疫苗的效果。</li></ul><p style=\"text-align: start; line-height: 1.5;\">通过遵循上述步骤，你可以确保疫苗接种过程顺利并最大程度地发挥其保护作用。记住，疫苗接种不仅是个人健康的保障，也是社会责任的一部分，共同构建一个更加健康的社会。</p>', '2024-10-30 22:02:08', 'admin', 2);
INSERT INTO `health_promotion` VALUES (3, '如何预防流行性感冒：全面指南', 'http://localhost:9090/files/download/1730296958480-1720683756874-如何预防流行性感冒.jpg', '<p style=\"line-height: 1.5;\">流行性感冒，简称流感，是由流感病毒引起的一种急性呼吸道传染病。它具有高度传染性，尤其是在冬季和春季，易在人群密集处迅速传播。为了保护自己和他人的健康，采取有效的预防措施至关重要。以下是预防流感的一些关键策略：</p><h4>1. 接种流感疫苗</h4><ul><li><strong>年度接种</strong>：流感病毒不断变异，因此每年都需要接种最新的流感疫苗。疫苗能有效预防流感病毒的不同株系，降低感染风险和减轻病情严重程度。</li><li><strong>适宜人群</strong>：几乎所有人都适合接种流感疫苗，尤其是儿童、老年人、孕妇以及患有慢性疾病的人群，他们感染流感后发展成重症的风险更高。</li></ul><h4>2. 维持良好的个人卫生习惯</h4><ul><li><strong>勤洗手</strong>：使用肥皂和流动水彻底清洁双手，特别是在触摸公共物品后，以及进食前。</li><li><strong>使用手消毒剂</strong>：当无法洗手时，使用含酒精的手消毒剂清洁双手。</li><li><strong>避免触摸面部</strong>：尽量不要用手触摸眼睛、鼻子和嘴巴，减少病毒进入体内的机会。</li></ul><h4>3. 增强自身免疫力</h4><ul><li><strong>均衡饮食</strong>：摄入富含维生素C、维生素D和其他微量元素的食物，增强身体抵抗力。</li><li><strong>充足睡眠</strong>：保证足够的休息，成人每晚建议睡眠7-9小时。</li><li><strong>适量运动</strong>：定期进行中等强度的身体活动，如快步走、游泳或骑自行车。</li><li><strong>避免过度压力</strong>：学会减压，通过冥想、瑜伽等方式保持心理健康。</li></ul><h4>4. 避免接触病毒源</h4><ul><li><strong>远离患病者</strong>：如果可能，避免与已知感染流感的人密切接触。</li><li><strong>佩戴口罩</strong>：在流感高发季节或人多拥挤的地方，佩戴医用口罩可以减少吸入病毒的风险。</li><li><strong>保持距离</strong>：与他人保持至少一米的距离，减少飞沫传播的可能性。</li></ul><h4>5. 保持室内空气流通</h4><ul><li><strong>开窗通风</strong>：定期开窗换气，保持室内空气新鲜。</li><li><strong>清洁消毒</strong>：定期对经常接触的表面，如桌面、门把手、开关等进行清洁和消毒。</li></ul><h4>6. 监测健康状况</h4><ul><li><strong>自我监测</strong>：注意自身是否有发热、咳嗽、喉咙痛等症状，一旦出现应及时就医。</li><li><strong>居家隔离</strong>：如果你感觉不适，尤其是有流感症状，应立即居家隔离，避免传染给他人。</li></ul><p style=\"line-height: 1.5;\">通过综合运用以上预防措施，可以显著降低感染流感的风险。记住，预防总是比治疗更为重要，让我们共同努力，守护自己和家人的健康。</p><p style=\"line-height: 1.5;\"><br></p>', '2024-10-30 22:02:39', 'admin', 1);
INSERT INTO `health_promotion` VALUES (4, '居家隔离：疾病预防的坚实防线', 'http://localhost:9090/files/download/1730297033782-1720490154289-疾病预防的坚实防线.jpg', '<p style=\"text-align: start; line-height: 2;\">在全球化背景下，疾病传播的速度和范围达到了前所未有的水平。从季节性流感到全球大流行的新型冠状病毒肺炎（COVID-19），每一次疫情的爆发都对公共卫生体系构成了严峻挑战。面对这一现实，居家隔离作为一种简单却高效的非药物干预措施，成为了控制疾病传播、减轻医疗系统压力的关键策略之一。本文旨在探讨居家隔离在疾病预防中的重要性，以及如何有效地实施居家隔离。</p><h4 style=\"text-align: start;\">居家隔离的意义</h4><p style=\"text-align: start; line-height: 2;\">居家隔离是指在出现疾病传播风险时，个人或家庭成员遵循公共卫生指导，在家中限制活动范围，减少与外界的接触，以防止病毒或细菌的进一步扩散。这种做法不仅有助于保护隔离者自身免受更广泛环境中的潜在感染，更重要的是，它通过切断传染链，为社区乃至整个社会筑起了一道坚实的健康防线。</p><h4 style=\"text-align: start;\">防控疾病的科学依据</h4><p style=\"text-align: start; line-height: 2;\">研究表明，许多呼吸道疾病，包括COVID-19，主要通过飞沫传播和密切接触传播。当感染者在公共场所活动时，病毒很容易通过咳嗽、打喷嚏甚至说话时产生的飞沫传播给他人。居家隔离通过减少人与人之间的直接接触，显著降低了病毒的传播速率，从而有效控制了疫情的蔓延。此外，对于已经感染但尚未出现症状的人群，居家隔离同样能够阻止他们在不知情的情况下成为病毒的传播媒介。</p><h4 style=\"text-align: start;\">实施居家隔离的有效策略</h4><ol><li style=\"text-align: start;\">积极响应官方指导：密切关注政府和公共卫生机构发布的最新信息，了解何时及如何实施居家隔离。</li><li style=\"text-align: start;\">准备充分的生活物资：提前储备食物、饮用水、药品和其他必需品，确保隔离期间的基本生活需求得到满足。</li><li style=\"text-align: start;\">保持良好的卫生习惯：勤洗手、定期清洁和消毒居住环境，避免共用个人物品，如毛巾、餐具等。</li><li style=\"text-align: start;\">维护心理健康：长期隔离可能会对人的精神健康造成影响。通过阅读、运动、在线学习等方式保持身心健康，同时与家人、朋友保持线上联系，减轻孤独感。</li><li style=\"text-align: start;\">合理安排日常生活：制定规律的作息时间，保证充足的睡眠，合理安排饮食，保持身体活力。</li><li style=\"text-align: start;\">及时寻求医疗帮助：如果出现发热、咳嗽等疑似感染症状，应立即联系医疗机构，遵循专业指导，必要时进行隔离观察或接受治疗。</li></ol><h4 style=\"text-align: start;\">结语</h4><p style=\"text-align: start; line-height: 1.5;\">居家隔离不仅是个人责任的体现，也是对社会公共健康的贡献。在面临疾病威胁时，每个人都应当成为自己健康的第一责任人，通过自觉遵守居家隔离规定，为遏制疾病传播贡献力量。通过共同努力，我们能够构建一个更加安全、健康的社会环境，有效应对未来的公共卫生挑战。</p>', '2024-10-30 22:03:55', 'admin', 4);

-- ----------------------------
-- Table structure for health_status
-- ----------------------------
DROP TABLE IF EXISTS `health_status`;
CREATE TABLE `health_status`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '状态名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '健康状况表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of health_status
-- ----------------------------
INSERT INTO `health_status` VALUES (1, '呼吸困难');
INSERT INTO `health_status` VALUES (2, '发热');
INSERT INTO `health_status` VALUES (3, '咳嗽');
INSERT INTO `health_status` VALUES (4, '正常');

-- ----------------------------
-- Table structure for notice
-- ----------------------------
DROP TABLE IF EXISTS `notice`;
CREATE TABLE `notice`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '公告标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '公告内容',
  `time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '发布时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '系统公告表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of notice
-- ----------------------------
INSERT INTO `notice` VALUES (1, '流感预防通知', '敬的市民朋友们： 随着2024年的到来，我们再次迎来了流感季节。流行性感冒（简称流感）是一种由流感病毒引起的急性呼吸道传染病，具有高度传染性，每年都会在全球范围内造成大量的病例，对公众健康构成重大威胁。为了保障您和家人的健康，我们特别发布本年度流感预防通知，希望每位市民都能积极参与，共同构建健康安全的社区环境。', '2024-07-16 15:51:17');
INSERT INTO `notice` VALUES (2, '小区封闭通知', '2024年10月份我们共封闭了3个小区，分别是明月小区、花园小区、爱尔兰小区，都在7月1日完成任务。', '2024-07-16 15:52:22');
INSERT INTO `notice` VALUES (3, '项目功能都测试完成，准备上线！', '经过半个月的学习和练习，终于把这个项目完成了，可以打包上线了！', '2024-07-16 15:52:56');

-- ----------------------------
-- Table structure for outward
-- ----------------------------
DROP TABLE IF EXISTS `outward`;
CREATE TABLE `outward`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` int(10) NULL DEFAULT NULL COMMENT '用户ID',
  `start` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '外出时间',
  `end` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '回归时间',
  `time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '申请时间',
  `reason` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '申请缘由',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审批状态',
  `check_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审批人',
  `check_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审批时间',
  `note` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审批说明',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '外出申请表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of outward
-- ----------------------------
INSERT INTO `outward` VALUES (4, 1, '2024-10-31 06:00:00', '2024-10-31 21:00:00', '2024-10-30 20:17:20', '女友在等我，我要出去约会！', '已通过', 'admin', '2024-10-30 20:34:36', '允许出去');
INSERT INTO `outward` VALUES (5, 2, '2024-10-31 06:00:00', '2024-10-31 20:00:00', '2024-10-30 20:28:40', '男友在等我，我要出去约会！', '待审批', NULL, NULL, NULL);

-- ----------------------------
-- Table structure for supplier_type
-- ----------------------------
DROP TABLE IF EXISTS `supplier_type`;
CREATE TABLE `supplier_type`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '类型名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '物资类型表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of supplier_type
-- ----------------------------
INSERT INTO `supplier_type` VALUES (1, '生活用品');
INSERT INTO `supplier_type` VALUES (2, '食物');
INSERT INTO `supplier_type` VALUES (3, '药物');

-- ----------------------------
-- Table structure for supplies
-- ----------------------------
DROP TABLE IF EXISTS `supplies`;
CREATE TABLE `supplies`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '物资图片',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '物资名称',
  `type_id` int(10) NULL DEFAULT NULL COMMENT '类型ID',
  `num` int(10) NULL DEFAULT NULL COMMENT '物资数量',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '物资简介',
  `unit` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '计量单位',
  `note` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '物资信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of supplies
-- ----------------------------
INSERT INTO `supplies` VALUES (1, 'http://localhost:9090/files/download/1730099176995-1720772043515-医用棉签.png', '医用棉签', 3, 100, '医用棉签是一种专门设计用于医疗环境下的卫生用品，主要用于皮肤消毒、伤口清理、涂抹药膏或液体、采样、小面积清洁等医疗操作。与普通棉签相比，医用棉签有更严格的质量和卫生标准，以确保使用的安全性。', '袋', '无');
INSERT INTO `supplies` VALUES (2, 'http://localhost:9090/files/download/1730099327250-1720664633966-消毒酒精300ml.jpg', '消毒酒精300ml', 1, 1, '消毒酒精是一种常用的消毒剂，主要成分是乙醇（酒精），通常用于皮肤消毒、小型器具表面清洁和医疗设备的初步消毒。消毒酒精的浓度非常重要，因为过高或过低的酒精浓度都会影响其消毒效果。最有效的消毒酒精浓度通常在70%至75%之间，这个范围内的酒精既能迅速蒸发，又能有效破坏微生物的细胞膜，从而杀灭大多数细菌和病毒。', '瓶', '无');
INSERT INTO `supplies` VALUES (3, 'http://localhost:9090/files/download/1730099372022-1720664543439-娃哈哈纯净水567ml.jpg', '娃哈哈纯净水596ml', 1, 986, '娃哈哈纯净水是杭州娃哈哈集团有限公司生产的一款饮用水产品，首次上市是在1996年。娃哈哈纯净水的主要特点是采用尖端的反渗透水处理技术，这种技术能有效去除水中的杂质、细菌以及有害金属，确保水质达到高度纯净的标准。', '瓶', '无');
INSERT INTO `supplies` VALUES (4, 'http://localhost:9090/files/download/1730099445196-1720664429138-面包.jpg', '面包', 2, 100, '面包是一种全球广泛食用的烘焙食品，主要由磨碎的谷物（通常是小麦）与水混合形成的面团，通过发酵、塑形和烘烤的过程制作而成。面包的历史悠久，可以追溯到石器时代，大约公元前8000年至公元前6000年，当时的人们开始种植谷物并尝试制作简单的扁饼。最早的发酵面包可能是在古埃及被发现的，据说是由野生酵母菌自然发酵的面团制成。', '个', '无');
INSERT INTO `supplies` VALUES (5, 'http://localhost:9090/files/download/1730099481154-1720664088963-飘柔洗头膏.jpg', '飘柔洗头膏', 1, 77, '飘柔（Rejoice）是全球知名的洗发水品牌，隶属于美国宝洁公司（Procter & Gamble, P&G）。自1989年10月飘柔进入中国市场以来，它便迅速成为了洗发水市场的领导品牌之一，以其出色的柔顺效果和丰富的护发产品线赢得了消费者的广泛认可。', '瓶', '无');
INSERT INTO `supplies` VALUES (6, 'http://localhost:9090/files/download/1730099523783-1720663941679-牙刷.jpg', '牙刷', 1, 121, '牙刷是一种日常生活中必不可少的清洁用品，主要用于清洁牙齿和保持口腔卫生。它通常由一个手柄和顶部的刷毛组成，人们会在刷毛上涂上牙膏，然后通过来回刷洗牙齿的各个部位来去除食物残渣、菌斑和牙垢，从而预防龋齿和牙周疾病。', '支', '无');
INSERT INTO `supplies` VALUES (7, 'http://localhost:9090/files/download/1730099581712-1720663793637-好来牙膏.jpg', '黑人牙膏', 1, 124, '好来牙膏的产品线覆盖了广泛的消费者需求，包括成人和儿童的不同口腔护理解决方案，致力于解决各种口腔问题，如牙齿美白、口气清新、牙齿敏感和牙龈健康等。品牌强调其产品的有效性和品质，承诺给用户带来健康的口腔和自信的笑容。', '盒', '无');
INSERT INTO `supplies` VALUES (8, 'http://localhost:9090/files/download/1730099631178-1720512727396-布洛芬混悬液.png', '布洛芬混悬液', 3, 321, '布洛芬混悬液是一种非甾体抗炎药（NSAID），属于芳基丙酸类药物，常用于儿童和成人以缓解疼痛和降低发热。主要用于缓解由普通感冒或流感引起的发热。缓解轻至中度疼痛，如头痛、关节痛、偏头痛、牙痛、肌肉痛和神经痛。特别适用于儿童，尤其是当体温超过38.5°C时。', '盒', '无');
INSERT INTO `supplies` VALUES (9, 'http://localhost:9090/files/download/1730099674491-1720512545616-维C银翘片.png', '维C银翘片', 1, 455, '维C银翘片是一种在中国广泛应用的中成药，主要用于治疗外感风热所引起的感冒症状。它结合了传统中药和现代药物成分，旨在缓解感冒引起的各种不适。帮助身体驱散外感风热，缓解感冒初期的症状，减轻因风热引起的发热、咽喉疼痛、口干等症状，能够缓解感冒带来的头痛、咳嗽、口干、咽喉疼痛等不适。', '盒', '无');
INSERT INTO `supplies` VALUES (10, 'http://localhost:9090/files/download/1730099699106-1720512448567-莲花清瘟胶囊.png', '莲花清瘟胶囊', 3, 321, '莲花清瘟胶囊（有时也称为连花清瘟胶囊）是一种中成药，主要用于治疗因热毒袭肺所引起的病症，尤其适用于流行性感冒（流感）的治疗。它的主要功效包括清瘟解毒和宣肺泄热，可以缓解由流感引发的一系列症状，如发热或高热、恶寒、肌肉酸痛、鼻塞流涕、咳嗽、头痛、咽干咽痛等。', '盒', '无');
INSERT INTO `supplies` VALUES (11, 'http://localhost:9090/files/download/1730099745597-1720512365779-多潘立酮.png', '多潘立酮', 3, 213, '奥美拉唑（Omeprazole）是一种常用的质子泵抑制剂（Proton Pump Inhibitor, PPI），主要用于治疗多种胃肠道疾病，其作用机理是通过抑制胃壁细胞上的质子泵（一种酶系统）来减少胃酸的分泌，从而达到治疗效果。', '盒', '无');
INSERT INTO `supplies` VALUES (12, 'http://localhost:9090/files/download/1730099767436-1720512279818-奥美拉唑.png', '奥美拉唑', 3, 213, '奥美拉唑（Omeprazole）是一种常用的质子泵抑制剂（Proton Pump Inhibitor, PPI），主要用于治疗多种胃肠道疾病，其作用机理是通过抑制胃壁细胞上的质子泵（一种酶系统）来减少胃酸的分泌，从而达到治疗效果。', '盒', '无');
INSERT INTO `supplies` VALUES (13, 'http://localhost:9090/files/download/1730099796071-1720512046063-布洛芬胶囊.png', '布洛芬胶囊', 3, 324, '布洛芬胶囊是一种常用的非处方解热镇痛及抗炎药物，其主要成分布洛芬（Ibuprofen）属于非甾体抗炎药（NSAIDs）。布洛芬通过抑制体内的环氧合酶（COX）来减少炎症介质——前列腺素的合成，从而达到镇痛、解热和抗炎的效果。', '盒', '无');
INSERT INTO `supplies` VALUES (14, 'http://localhost:9090/files/download/1730099840416-1720431962819-999感冒灵.jpg', '999感冒灵', 3, 324, '999感冒灵是一种常用的非处方药，主要用于缓解普通感冒及流行性感冒引起的头痛、发热、鼻塞、流涕、咽痛等症状。其主要成分配方包括对乙酰氨基酚、咖啡因、马来酸氯苯那敏（扑尔敏）和中药成分，如金银花、野菊花、板蓝根等。', '盒', '无');

-- ----------------------------
-- Table structure for supplies_apply
-- ----------------------------
DROP TABLE IF EXISTS `supplies_apply`;
CREATE TABLE `supplies_apply`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` int(10) NULL DEFAULT NULL COMMENT '用户ID',
  `supplies_id` int(10) NULL DEFAULT NULL COMMENT '物资ID',
  `num` int(10) NULL DEFAULT NULL COMMENT '申请数量',
  `reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '申请理由',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '送达地址',
  `apply_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '申请时间',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审批状态',
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审批人',
  `note` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审批备注',
  `check_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审批时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '物资申请表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of supplies_apply
-- ----------------------------
INSERT INTO `supplies_apply` VALUES (1, 1, 5, 1, '我家没有洗头膏了', '安徽省合肥市666号', '2024-10-28 16:44:05', '已拒绝', 'admin', '物资紧张', '2024-10-28 17:29:06');
INSERT INTO `supplies_apply` VALUES (2, 1, 6, 2, '家里没牙刷了', '安徽省合肥市666号', '2024-10-28 16:44:05', '已签收', 'zhangsan', '允许申请', '2024-10-28 17:38:58');
INSERT INTO `supplies_apply` VALUES (3, 1, 9, 1, '我需要这个', '安徽省合肥市666号', '2024-10-28 17:31:33', '已通过', 'admin', '允许派送', '2024-10-31 18:00:37');
INSERT INTO `supplies_apply` VALUES (4, 2, 5, 1, '12', '1212', '2024-10-28 17:45:29', '已通过', 'admin', '允许派送', '2024-10-31 18:00:45');

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '账号',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '密码',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '姓名',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '头像',
  `role` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '角色',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电话',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '邮箱',
  `community_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '社区ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (1, 'zhangsan', '123456', '张三', 'http://localhost:9090/files/download/1729862429623-柴犬.jpeg', 'USER', '18899990000', 'zhangsan@xm.com', '4');
INSERT INTO `user` VALUES (2, 'lisi', '123456', '李四', 'http://localhost:9090/files/download/1729862496201-柯基.jpeg', 'USER', '18877776666', 'lisi@xm.com', '1');
INSERT INTO `user` VALUES (4, 'wangwu', '123456', '王五', 'http://localhost:9090/files/download/1729868002296-拉布拉多.jpeg', 'USER', '18877775555', 'wangwu@xm.com', '3');

-- ----------------------------
-- Table structure for vaccine
-- ----------------------------
DROP TABLE IF EXISTS `vaccine`;
CREATE TABLE `vaccine`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '疫苗图片',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '疫苗名称',
  `code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '疫苗批号',
  `produce` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '生产厂家',
  `type_id` int(10) NULL DEFAULT NULL COMMENT '类型ID',
  `dose` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '疫苗剂量',
  `purpose` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '疫苗作用',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '疫苗信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of vaccine
-- ----------------------------
INSERT INTO `vaccine` VALUES (1, 'http://localhost:9090/files/download/1730122990085-1720663643187-麻疹疫苗.png', '麻疹疫苗', 'MZ-hd342517-2345', '武汉生物医药生产有限公司', 5, '单剂', '疹疫苗的作用是预防麻疹（measles），这是一种高度传染性的病毒性疾病，由麻疹病毒引起。麻疹疫苗通常是一种减毒活疫苗，意味着疫苗中包含的是经过削弱但仍存活的病毒株，这样可以在体内引发免疫反应，但不会导致疾病。接种麻疹疫苗的主要目标是刺激人体免疫系统产生特异性抗体，以防止麻疹病毒的感染。');
INSERT INTO `vaccine` VALUES (2, 'http://localhost:9090/files/download/1730123093517-1720663521550-脊髓灰质炎灭活疫苗（IPV）.png', '脊髓灰质炎灭活疫苗（IPV）', 'PV-hd12543-3467', '杭州生物医药生产有限公司', 1, '单剂', '脊髓灰质炎灭活疫苗（Inactivated Poliovirus Vaccine，IPV）是一种用于预防脊髓灰质炎（俗称小儿麻痹症）的疫苗。脊髓灰质炎是由脊髓灰质炎病毒引起的急性传染病，该病毒主要侵犯神经系统，可能导致肢体肌肉萎缩和瘫痪，严重时甚至危及生命。');
INSERT INTO `vaccine` VALUES (3, 'http://localhost:9090/files/download/1730123136802-1720663338435-重组乙肝疫苗.png', '重组乙肝疫苗', 'YY-dh2345-2346', '合肥生物医药有限公司', 5, '单剂', '重组乙肝疫苗是一种预防乙型肝炎病毒感染的疫苗，它的作用主要是通过刺激人体免疫系统产生特异性的抗体来保护接种者免受乙型肝炎病毒（HBV）的侵害。重组乙肝疫苗含有纯化的乙型肝炎表面抗原（HBsAg），这是通过基因工程在宿主细胞（如酵母或哺乳动物细胞）中表达并纯化得到的。这些抗原与自然感染中的病毒表面抗原相似，但不包含病毒的遗传物质，因此不具备感染性。');
INSERT INTO `vaccine` VALUES (4, 'http://localhost:9090/files/download/1730123168039-1720663204047-肺炎链球菌疫苗.png', '肺炎链球菌疫苗', 'fy-hd3425-4632', '武汉生物医药有限公司', 4, '多剂', '肺炎链球菌疫苗主要用于预防由肺炎链球菌（Streptococcus pneumoniae）引起的疾病，这种细菌是导致肺炎、脑膜炎、败血症和其他严重感染的重要原因。肺炎链球菌疫苗有两种主要类型：多糖疫苗（如23价肺炎球菌多糖疫苗）和结合疫苗（如7价、10价、13价肺炎球菌结合疫苗）。');
INSERT INTO `vaccine` VALUES (5, 'http://localhost:9090/files/download/1730123222275-1720663054311-乙型流感嗜血杆菌（Hib）疫苗.png', '乙型流感嗜血杆菌（Hib）疫苗', 'HB-dh2354-1212', '武汉生物有限公司', 1, '单剂', '乙型流感嗜血杆菌（Hib）疫苗的作用是预防由Hib细菌引起的侵袭性感染。Hib是一种可以引起多种严重疾病的细菌，特别是对婴幼儿和儿童构成重大威胁。在Hib疫苗被广泛使用之前，Hib是导致儿童脑膜炎、肺炎、败血症、关节炎、会厌炎和蜂窝组织炎等严重疾病的最常见原因。');
INSERT INTO `vaccine` VALUES (6, 'http://localhost:9090/files/download/1730123281008-1720513721002-水痘疫苗.png', '水痘疫苗', 'YM-sd2345-3465', '上海生物医药有限公司', 1, '单剂', '水痘疫苗的作用主要是预防水痘（Varicella）和由水痘-带状疱疹病毒（Varicella-Zoster Virus, VZV）引起的并发症。水痘是一种高度传染性的疾病，尤其是在儿童中常见，但它也可以影响成年人，并可能导致严重的并发症。');
INSERT INTO `vaccine` VALUES (7, 'http://localhost:9090/files/download/1730123324071-1720513603459-乙肝疫苗.png', '乙肝疫苗', 'YG-zh234-34134', '合肥生物医药有限公司', 5, '单剂', '乙肝疫苗的主要作用是预防乙型肝炎病毒感染。乙型肝炎是由乙型肝炎病毒（HBV）引起的，这种病毒可以导致急性或慢性肝炎，如果不加以控制，还可能发展成肝硬化或肝癌。\n乙肝疫苗是一种灭活或重组的疫苗，它并不含有活性的病毒，而是含有病毒的表面抗原（HBsAg），这是病毒外壳的一部分。当人体接种乙肝疫苗后，免疫系统会被激发，开始产生针对HBsAg的抗体。这些抗体被称为乙肝表面抗体（anti-HBs），它们能够识别并中和乙型肝炎病毒，防止病毒进一步感染肝脏细胞。');
INSERT INTO `vaccine` VALUES (8, 'http://localhost:9090/files/download/1730123360911-1720513233070-新冠疫苗AMD.png', '新冠疫苗AMD', 'XG-x32467-4537', '合肥生物医药有限公司', 5, '多剂', '接种新冠疫苗是预防新冠病毒感染的重要手段。研究表明，接种新冠疫苗可以显著降低感染新冠病毒的风险，并且减少严重病例和死亡率的发生。同时，疫苗还有助于减少病毒在人群中的传播。随着接种人数的提升，更多人群将建立起免疫力，病毒传播的机会将大大减少。');
INSERT INTO `vaccine` VALUES (9, 'http://localhost:9090/files/download/1730123390268-1720513472617-狂犬疫苗.png', '狂犬疫苗', 'AD-k3186-5210', '上海生物医药有限公司', 6, '单剂', '狂犬疫苗的主要作用是预防狂犬病，这是一种由狂犬病病毒引起的急性病毒性脑炎，一旦症状出现，几乎总是致命的。');

-- ----------------------------
-- Table structure for vaccine_address
-- ----------------------------
DROP TABLE IF EXISTS `vaccine_address`;
CREATE TABLE `vaccine_address`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '接种点名称',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '接种点地址',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '疫苗接种点表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of vaccine_address
-- ----------------------------
INSERT INTO `vaccine_address` VALUES (1, '雅韵花园卫生站', '合肥市蜀山区雅韵花园南门往西300米处');
INSERT INTO `vaccine_address` VALUES (2, '悦城雅居卫生站', '合肥市肥东县悦城雅居南门右转300米');
INSERT INTO `vaccine_address` VALUES (3, '书香门第卫生站', '合肥市市政务中心书香门第小区北门左转150米');
INSERT INTO `vaccine_address` VALUES (4, '明月花园卫生站', '合肥市蜀山区明月花园南门向西走150米处卫生站');

-- ----------------------------
-- Table structure for vaccine_apply
-- ----------------------------
DROP TABLE IF EXISTS `vaccine_apply`;
CREATE TABLE `vaccine_apply`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` int(10) NULL DEFAULT NULL COMMENT '用户ID',
  `vaccine_id` int(10) NULL DEFAULT NULL COMMENT '疫苗ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '身份证号',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '手机号',
  `time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '预约时间',
  `reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '预约理由',
  `address_id` int(10) NULL DEFAULT NULL COMMENT '站点ID',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审批状态',
  `apply_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审批人',
  `note` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审批备注',
  `check_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审批时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '疫苗申请表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of vaccine_apply
-- ----------------------------
INSERT INTO `vaccine_apply` VALUES (1, 1, 1, '张无忌', '342425200010101212', '1889990000', '2024-10-29 09:00:00', '我想打疫苗666', 2, '已通过', 'admin', '允许申请', '2024-10-30 15:39:26');
INSERT INTO `vaccine_apply` VALUES (2, 1, 2, '张无忌', '342425200010101212', '18877776666', '2024-10-31 13:00:00', '我要打疫苗', 1, '已拒绝', 'admin', '不允许申请', '2024-10-30 15:41:23');
INSERT INTO `vaccine_apply` VALUES (3, 1, 7, '张三', '12121212121212121', '18877776666', '2024-11-01 00:00:00', '灌灌灌灌', 3, '待审批', NULL, NULL, NULL);
INSERT INTO `vaccine_apply` VALUES (4, 2, 2, '李四', '232323199987122312', '18800009999', '2024-11-01 00:00:00', '我要打疫苗', 2, '待审批', NULL, NULL, NULL);

-- ----------------------------
-- Table structure for vaccine_type
-- ----------------------------
DROP TABLE IF EXISTS `vaccine_type`;
CREATE TABLE `vaccine_type`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '类型名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '疫苗类型表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of vaccine_type
-- ----------------------------
INSERT INTO `vaccine_type` VALUES (1, '类毒素疫苗');
INSERT INTO `vaccine_type` VALUES (2, '亚单位疫苗');
INSERT INTO `vaccine_type` VALUES (3, 'DNA疫苗');
INSERT INTO `vaccine_type` VALUES (4, '腺病毒载体');
INSERT INTO `vaccine_type` VALUES (5, 'mRNA疫苗');
INSERT INTO `vaccine_type` VALUES (6, '灭活疫苗');

SET FOREIGN_KEY_CHECKS = 1;
