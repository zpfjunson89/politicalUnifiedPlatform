// axios config
axios.defaults.baseURL = '/';
axios.defaults.headers.post['Content-Type'] = 'application/json';

// http状态码
var HTTP = {};
HTTP.OK = 200;

HTTP.REDIRECT = 201;

// 公共函数
var util = {};
// 常量
util.const = {
    pageSize: 10,
    like: '%:',
    range: '~:',
    rangeTag: '~',
    nil: 'nil'
};
/**
 * 计算总页数
 * @param records 总记录数
 * @param pageSize 分页大小
 */
util.calculatePageCount = function (records, pageSize) {
    return records % pageSize == 0 ? (records / pageSize) : (records / pageSize + 1);
};

/**
 * 计算分页查询起始索引
 * @param currentPage 当前页
 * @param pageSize 分页大小
 */
util.calculateStartIndex = function (currentPage, pageSize) {
    return (currentPage - 1) * pageSize;
}
/**
 * 判断传入的字符串是否为空
 * @param v
 * @returns {boolean}
 */
util.isEmpty = function (v) {
    return v == null || v === '' || v === undefined || v === 'undefined' || (util.isArray(v) && v.length == 0);
}
/**
 * 判断传入的值是否是一个javascript数组对象
 * @param v
 * @returns {boolean}
 */
util.isArray = function (v) {
    return Object.prototype.toString.apply(v) === '[object Array]';
};
/**
 * 对象克隆
 * @param obj 目标
 */
util.clone = function (obj) {
    var data = {};
    for (var key in obj) {
        if (util.isArray(obj[key])) {
            data[key] = [];
            obj[key].forEach(function (v) {
                data[key].push(util.clone(v));
            });
        } else {
            data[key] = obj[key];
        }
    }
    return data;
}
/**
 * 数据重置
 * @param obj
 */
util.reset = function (obj) {
    for (var key in obj) {
        if (util.isEmpty(obj[key])) continue;
        if (typeof obj[key] == 'object') {
            util.reset(obj[key]);
        } else if (typeof obj[key] == 'string') {
            obj[key] = '';
        } else if (obj[key] instanceof Array) {
            obj[key] = [];
        } else {
            obj[key] = null;
        }
    }
}

/**
 * 把字符串转换成时间
 * @param v
 * @returns {*}
 */
util.time = function (v) {
    if (util.isEmpty(v)) {
        return '';
    }
    return moment(v, 'HH:mm').toDate()
}

/**
 * 把时间转换成字符串
 * @param v
 */
util.timeFormat = function (v) {
    if (util.isEmpty(v)) {
        return '';
    }

    return moment(v).format('HH:mm');
}

/**
 * 对象深度拷贝
 * @param v
 * @returns {any}
 */
util.deepClone = function (v) {
    return JSON.parse(JSON.stringify(v));
}
