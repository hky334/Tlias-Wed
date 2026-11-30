package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageResult<T> {//后端需要给前端返回·的结果
private Long total;
private List<T> rows; // 当前页的数据列表（比如第1页的10条记录）
}


// {
// 		"total": 100,           // 总共有100个员工
// 		"rows": [               // 当前页的数据
// 		{"id": 1, "name": "张三", ...},
// 		{"id": 2, "name": "李四", ...}
// 		]
// 		}