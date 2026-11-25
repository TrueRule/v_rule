ALTER TABLE `user`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `operation_log`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称',
  ADD COLUMN `update_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP;

ALTER TABLE `line`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `user_line`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `operate_permission`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `user_operate`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `scene`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `data_source`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `data_source_function`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `create_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称',
  ADD COLUMN `update_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP;

ALTER TABLE `data_category`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `data_category_detail`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `data_category_detail_calc`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `rule`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `rule_set`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `rule_tree`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `rule_tree_detail`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `product`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `product_interest`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `product_period`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `product_limit`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `product_custom`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `product_dynamic_limit`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `product_dynamic_period`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `strategy`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `strategy_rule_detail`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `divide`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `divide_product`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `deploy`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `result_action`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `model`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `list_manage`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `feature`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `feature_detail`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';

ALTER TABLE `ai_key`
  ADD COLUMN `create_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '创建人ID',
  ADD COLUMN `create_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '创建人名称',
  ADD COLUMN `update_by_id` int(11) NOT NULL DEFAULT 0 COMMENT '更新人ID',
  ADD COLUMN `update_by` varchar(32) NOT NULL DEFAULT 'system' COMMENT '更新人名称';
