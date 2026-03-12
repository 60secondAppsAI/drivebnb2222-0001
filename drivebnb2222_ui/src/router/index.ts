import { createRouter, createWebHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import Propertys from '../components/Propertys.vue';
import PropertyDetail from '../components/PropertyDetail.vue';
import Users from '../components/Users.vue';
import UserDetail from '../components/UserDetail.vue';
import Reservations from '../components/Reservations.vue';
import ReservationDetail from '../components/ReservationDetail.vue';
import Reviews from '../components/Reviews.vue';
import ReviewDetail from '../components/ReviewDetail.vue';
import Payments from '../components/Payments.vue';
import PaymentDetail from '../components/PaymentDetail.vue';
import Amenitys from '../components/Amenitys.vue';
import AmenityDetail from '../components/AmenityDetail.vue';
import PropertyImages from '../components/PropertyImages.vue';
import PropertyImageDetail from '../components/PropertyImageDetail.vue';
import BookingHistorys from '../components/BookingHistorys.vue';
import BookingHistoryDetail from '../components/BookingHistoryDetail.vue';
import HostResponses from '../components/HostResponses.vue';
import HostResponseDetail from '../components/HostResponseDetail.vue';
import CancellationPolicys from '../components/CancellationPolicys.vue';
import CancellationPolicyDetail from '../components/CancellationPolicyDetail.vue';
import CleaningFees from '../components/CleaningFees.vue';
import CleaningFeeDetail from '../components/CleaningFeeDetail.vue';
import Locations from '../components/Locations.vue';
import LocationDetail from '../components/LocationDetail.vue';
import Experiences from '../components/Experiences.vue';
import ExperienceDetail from '../components/ExperienceDetail.vue';
import WishLists from '../components/WishLists.vue';
import WishListDetail from '../components/WishListDetail.vue';
import InstantBooks from '../components/InstantBooks.vue';
import InstantBookDetail from '../components/InstantBookDetail.vue';
import TravelCredits from '../components/TravelCredits.vue';
import TravelCreditDetail from '../components/TravelCreditDetail.vue';
import SupportTickets from '../components/SupportTickets.vue';
import SupportTicketDetail from '../components/SupportTicketDetail.vue';
import Ratings from '../components/Ratings.vue';
import RatingDetail from '../components/RatingDetail.vue';
import PropertyRules from '../components/PropertyRules.vue';
import PropertyRuleDetail from '../components/PropertyRuleDetail.vue';

const routes = [
  {
    path: '/',
    name: 'home',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: MyDashboard
  },
  
  // Dynamic module routes
  {
    path: '/propertys',
    name: 'Propertys',
    component: Propertys
  },
  {
    path: '/property/:id',
    name: 'PropertyDetail',
    component: PropertyDetail,
    props: true
  },
  {
    path: '/users',
    name: 'Users',
    component: Users
  },
  {
    path: '/user/:id',
    name: 'UserDetail',
    component: UserDetail,
    props: true
  },
  {
    path: '/reservations',
    name: 'Reservations',
    component: Reservations
  },
  {
    path: '/reservation/:id',
    name: 'ReservationDetail',
    component: ReservationDetail,
    props: true
  },
  {
    path: '/reviews',
    name: 'Reviews',
    component: Reviews
  },
  {
    path: '/review/:id',
    name: 'ReviewDetail',
    component: ReviewDetail,
    props: true
  },
  {
    path: '/payments',
    name: 'Payments',
    component: Payments
  },
  {
    path: '/payment/:id',
    name: 'PaymentDetail',
    component: PaymentDetail,
    props: true
  },
  {
    path: '/amenitys',
    name: 'Amenitys',
    component: Amenitys
  },
  {
    path: '/amenity/:id',
    name: 'AmenityDetail',
    component: AmenityDetail,
    props: true
  },
  {
    path: '/propertyImages',
    name: 'PropertyImages',
    component: PropertyImages
  },
  {
    path: '/propertyImage/:id',
    name: 'PropertyImageDetail',
    component: PropertyImageDetail,
    props: true
  },
  {
    path: '/bookingHistorys',
    name: 'BookingHistorys',
    component: BookingHistorys
  },
  {
    path: '/bookingHistory/:id',
    name: 'BookingHistoryDetail',
    component: BookingHistoryDetail,
    props: true
  },
  {
    path: '/hostResponses',
    name: 'HostResponses',
    component: HostResponses
  },
  {
    path: '/hostResponse/:id',
    name: 'HostResponseDetail',
    component: HostResponseDetail,
    props: true
  },
  {
    path: '/cancellationPolicys',
    name: 'CancellationPolicys',
    component: CancellationPolicys
  },
  {
    path: '/cancellationPolicy/:id',
    name: 'CancellationPolicyDetail',
    component: CancellationPolicyDetail,
    props: true
  },
  {
    path: '/cleaningFees',
    name: 'CleaningFees',
    component: CleaningFees
  },
  {
    path: '/cleaningFee/:id',
    name: 'CleaningFeeDetail',
    component: CleaningFeeDetail,
    props: true
  },
  {
    path: '/locations',
    name: 'Locations',
    component: Locations
  },
  {
    path: '/location/:id',
    name: 'LocationDetail',
    component: LocationDetail,
    props: true
  },
  {
    path: '/experiences',
    name: 'Experiences',
    component: Experiences
  },
  {
    path: '/experience/:id',
    name: 'ExperienceDetail',
    component: ExperienceDetail,
    props: true
  },
  {
    path: '/wishLists',
    name: 'WishLists',
    component: WishLists
  },
  {
    path: '/wishList/:id',
    name: 'WishListDetail',
    component: WishListDetail,
    props: true
  },
  {
    path: '/instantBooks',
    name: 'InstantBooks',
    component: InstantBooks
  },
  {
    path: '/instantBook/:id',
    name: 'InstantBookDetail',
    component: InstantBookDetail,
    props: true
  },
  {
    path: '/travelCredits',
    name: 'TravelCredits',
    component: TravelCredits
  },
  {
    path: '/travelCredit/:id',
    name: 'TravelCreditDetail',
    component: TravelCreditDetail,
    props: true
  },
  {
    path: '/supportTickets',
    name: 'SupportTickets',
    component: SupportTickets
  },
  {
    path: '/supportTicket/:id',
    name: 'SupportTicketDetail',
    component: SupportTicketDetail,
    props: true
  },
  {
    path: '/ratings',
    name: 'Ratings',
    component: Ratings
  },
  {
    path: '/rating/:id',
    name: 'RatingDetail',
    component: RatingDetail,
    props: true
  },
  {
    path: '/propertyRules',
    name: 'PropertyRules',
    component: PropertyRules
  },
  {
    path: '/propertyRule/:id',
    name: 'PropertyRuleDetail',
    component: PropertyRuleDetail,
    props: true
  },

  // Core application routes
  {
    path: '/signin',
    name: 'SignIn',
    component: SignIn
  },
//  {
//    path: '/users',
//    name: 'Users',
//    component: Users,
//    meta: { requiresAuth: true }
//  },
  {
    path: '/settings',
    name: 'Settings',
    component: Settings,
    meta: { requiresAuth: true }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
];

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { top: 0 };
  }
});

// Navigation guard for authentication
router.beforeEach((to, from, next) => {
  const auth = useAuth();
  
  if (to.meta.requiresAuth && !auth.isAuthenticated) {
    next({ name: 'SignIn', query: { redirect: to.fullPath } });
  } else if (to.name === 'SignIn' && auth.isAuthenticated) {
    next({ name: 'Dashboard' });
  } else {
    next();
  }
});

export default router;
