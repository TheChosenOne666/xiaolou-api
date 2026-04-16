import { GithubOutlined } from '@ant-design/icons';
import { DefaultFooter } from '@ant-design/pro-components';
import '@umijs/max';
const Footer: React.FC = () => {
  const defaultMessage = 'API接口开放平台-小楼出品';
  const currentYear = new Date().getFullYear();
  return (
    <DefaultFooter
      style={{
        background: 'none',
      }}
      copyright={`${currentYear} ${defaultMessage}`}
      links={[
        {
          key: '小楼接口',
          title: '小楼接口',
          href: 'https://github.com/TheChosenOne666',
          blankTarget: true,
        },
        {
          key: 'github',
          title: <GithubOutlined />,
          href: 'https://github.com/TheChosenOne666',
          blankTarget: true,
        },
        {
          key: '小楼接口',
          title: '小楼接口',
          href: 'https://github.com/TheChosenOne666',
          blankTarget: true,
        },
      ]}
    />
  );
};
export default Footer;
