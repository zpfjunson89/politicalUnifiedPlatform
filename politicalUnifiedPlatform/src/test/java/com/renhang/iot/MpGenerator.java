package com.renhang.iot;
import java.sql.Types;
import java.util.Collections;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.rules.DateType;
import com.baomidou.mybatisplus.generator.config.rules.DbColumnType;
import com.baomidou.mybatisplus.generator.config.rules.NamingStrategy;
/**
 * @author zhangpenghui
 * @version 1.0
 * @date 2017/06/28 17:37
 * @description MyBatisPlus自动生成
 */
public class MpGenerator {

    /**
     * <p>
     *  生成演示
     * </p>
     */
    @SuppressWarnings("deprecation")
	public static void main(String[] args) {
    	String url =
                "jdbc:dm://127.0.0.1:5432/WATERUSER?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true";
        String username = "wateruser";
        String password = "renhangNo1!";
        // 获取当前项目路径
        String projectPath = System.getProperty("user.dir");
        FastAutoGenerator.create(url, username, password)
                // 全局配置
                .globalConfig(builder -> {
                    builder
                            .author("zhangpenghui") // 作者名称
                            .dateType(DateType.ONLY_DATE) // 时间策略
                            .commentDate("yyyy-MM-dd") // 注释日期
                            .outputDir(projectPath + "/src/main/java") // 输出目录
                            .disableOpenDir(); // 生成后禁止打开所生成的系统目录
                })
                // java和数据库字段的类型转换
                .dataSourceConfig(builder -> builder.typeConvertHandler((globalConfig, typeRegistry, metaInfo) -> {
                    int typeCode = metaInfo.getJdbcType().TYPE_CODE;
                    if (typeCode == Types.SMALLINT || typeCode == Types.TINYINT) {
                        // 自定义类型转换
                        return DbColumnType.INTEGER;
                    }
                    return typeRegistry.getColumnType(metaInfo);
                }))
 
                // 包配置
                .packageConfig(builder -> {
                    builder.parent("com.renhang.iot.project") // 父包名
                            // .moduleName("task") // 模块包名
                            .controller("web.iot").entity("entity.iot") // 实体类包名
                            .service("service.iot") // service包名
                            .serviceImpl("service.iot.impl") // serviceImpl包名
                            .mapper("mapper.iot") // mapper包名
                            .xml("mapper.iot.xml").pathInfo(Collections.singletonMap(OutputFile.xml,
                                    projectPath + "/src/main/java/com/renhang/iot/project/mapper/iot/xml"))
                            .build();
                })
 
                // 策略配置
                .strategyConfig(builder -> {
                    builder.enableCapitalMode()// 驼峰
                            .enableSkipView()// 跳过视图
                            .disableSqlFilter()
                            // .addTablePrefix("t_") // 增加过滤表前缀
                            // .addTableSuffix("_db") // 增加过滤表后缀
                            // .addFieldPrefix("t_") // 增加过滤字段前缀
                            // .addFieldSuffix("_field") // 增加过滤字段后缀
                            .addInclude("m_notification_info",
                            		"m_notification_attachment_info",
                            		"m_notification_receiver_info",
                            		"m_notification_read_info") // 你的表名称
 
                            // Entity 策略配置
                            .entityBuilder().enableFileOverride()
                            .enableRemoveIsPrefix() // 开启boolean类型字段移除is前缀
                            .enableTableFieldAnnotation() // 开启生成实体时生成的字段注解
                            .versionColumnName("version") // 乐观锁数据库字段
                            .versionPropertyName("version") // 乐观锁实体类名称
                            .logicDeleteColumnName("delflag") // 逻辑删除数据库中字段名
                            .logicDeletePropertyName("delFlag") // 逻辑删除实体类中的字段名
                            .naming(NamingStrategy.underline_to_camel) // 表名 下划线 -》 驼峰命名
                            .columnNaming(NamingStrategy.underline_to_camel) // 字段名 下划线 -》 驼峰命名
                            .idType(IdType.ASSIGN_ID) // 主键生成策略 雪花算法生成id
                            .formatFileName("%s") // Entity 文件名称
                            // .addTableFills(new Column("create_time", FieldFill.INSERT)) // 表字段填充
                            // .addTableFills(new Column("update_time", FieldFill.INSERT_UPDATE)) // 表字段填充
                            // .enableColumnConstant()
                            // .enableActiveRecord()//MPlus中启用ActiveRecord模式，生成的实体类会继承activerecord.Model类，直接进行数据库操作
 
                            // Controller 策略配置
                            
                            // Service 策略配置
                            .serviceBuilder().enableFileOverride().formatServiceFileName("%sService") // Service 文件名称
                            .formatServiceImplFileName("%sServiceImpl") // ServiceImpl 文件名称
 
                            // Mapper 策略配置
                            .mapperBuilder().enableFileOverride().enableMapperAnnotation() // 开启@Mapper
                            .enableBaseColumnList() // 启用 columnList (通用查询结果列)
                            .enableBaseResultMap() // 启动resultMap
                            .formatMapperFileName("%sMapper") // Mapper 文件名称
                            .formatXmlFileName("%sMapper"); // Xml 文件名称
                })
                //.templateEngine(new FreemarkerTemplateEngine()) // 使用Freemarker模板引擎
                .execute();
        System.out.println("执行成功============");
    }


    	
    	
    	
    	
    	
    	
    	
    	
    
}
