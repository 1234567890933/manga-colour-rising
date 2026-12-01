package c.d.b.a.e.a;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import java.util.Collections;
import java.util.Map;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public final class m8 implements f8<ir> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<String, Integer> f5997d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.b.a.a.v.d f5998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final of f5999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fk0 f6000c;

    static {
        String[] strArr = {"resize", "playVideo", "storePicture", "createCalendarEvent", "setOrientationProperties", "closeResizedAd", "unload"};
        Integer[] numArr = {1, 2, 3, 4, 5, 6, 7};
        b.f.a aVar = new b.f.a(7);
        for (int i = 0; i < 7; i++) {
            aVar.put(strArr[i], numArr[i]);
        }
        f5997d = Collections.unmodifiableMap(aVar);
    }

    public m8(c.d.b.a.a.v.d dVar, of ofVar, fk0 fk0Var) {
        this.f5998a = dVar;
        this.f5999b = ofVar;
        this.f6000c = fk0Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:167:0x033f  */
    /* JADX WARN: Code duplicated, block: B:211:0x0417  */
    /* JADX WARN: Code duplicated, block: B:213:0x041a A[Catch: all -> 0x0610, TryCatch #0 {, blocks: (B:94:0x01d5, B:97:0x01db, B:280:0x060e, B:98:0x01e0, B:101:0x01eb, B:104:0x01fa, B:106:0x0202, B:108:0x0210, B:109:0x0222, B:111:0x0230, B:112:0x0242, B:114:0x0250, B:115:0x0262, B:117:0x0270, B:118:0x0282, B:120:0x0290, B:121:0x029e, B:123:0x02ac, B:124:0x02ae, B:126:0x02b2, B:128:0x02b6, B:130:0x02be, B:133:0x02c6, B:137:0x02e5, B:210:0x0414, B:213:0x041a, B:215:0x0438, B:217:0x043c, B:219:0x0449, B:221:0x0483, B:254:0x0537, B:260:0x054d, B:261:0x0550, B:262:0x0568, B:263:0x0583, B:265:0x058b, B:266:0x0594, B:268:0x05ba, B:270:0x05ca, B:272:0x05d4, B:274:0x05e4, B:271:0x05cf, B:255:0x053b, B:256:0x053f, B:257:0x0545, B:258:0x0549, B:220:0x0480, B:144:0x02f5, B:146:0x02f9, B:174:0x034c, B:185:0x03ac, B:187:0x03b1, B:189:0x03b4, B:191:0x03b9, B:194:0x03bf, B:176:0x0359, B:180:0x037a, B:178:0x0366, B:179:0x0373, B:182:0x0383, B:183:0x0398, B:184:0x03a5, B:195:0x03d1, B:201:0x03f6, B:207:0x0407, B:204:0x03fd, B:206:0x0405, B:198:0x03ee, B:200:0x03f4), top: B:306:0x01d5, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:242:0x051e  */
    /* JADX WARN: Code duplicated, block: B:258:0x0549 A[Catch: all -> 0x0610, PHI: r14
      0x0549: PHI (r14v4 int) = (r14v3 int), (r14v7 int) binds: [B:244:0x0523, B:252:0x0534] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:94:0x01d5, B:97:0x01db, B:280:0x060e, B:98:0x01e0, B:101:0x01eb, B:104:0x01fa, B:106:0x0202, B:108:0x0210, B:109:0x0222, B:111:0x0230, B:112:0x0242, B:114:0x0250, B:115:0x0262, B:117:0x0270, B:118:0x0282, B:120:0x0290, B:121:0x029e, B:123:0x02ac, B:124:0x02ae, B:126:0x02b2, B:128:0x02b6, B:130:0x02be, B:133:0x02c6, B:137:0x02e5, B:210:0x0414, B:213:0x041a, B:215:0x0438, B:217:0x043c, B:219:0x0449, B:221:0x0483, B:254:0x0537, B:260:0x054d, B:261:0x0550, B:262:0x0568, B:263:0x0583, B:265:0x058b, B:266:0x0594, B:268:0x05ba, B:270:0x05ca, B:272:0x05d4, B:274:0x05e4, B:271:0x05cf, B:255:0x053b, B:256:0x053f, B:257:0x0545, B:258:0x0549, B:220:0x0480, B:144:0x02f5, B:146:0x02f9, B:174:0x034c, B:185:0x03ac, B:187:0x03b1, B:189:0x03b4, B:191:0x03b9, B:194:0x03bf, B:176:0x0359, B:180:0x037a, B:178:0x0366, B:179:0x0373, B:182:0x0383, B:183:0x0398, B:184:0x03a5, B:195:0x03d1, B:201:0x03f6, B:207:0x0407, B:204:0x03fd, B:206:0x0405, B:198:0x03ee, B:200:0x03f4), top: B:306:0x01d5, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:276:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c2 A[PHI: r0 r2
      0x01c2: PHI (r0v60 java.lang.String) = (r0v54 java.lang.String), (r0v62 java.lang.String) binds: [B:87:0x01c0, B:61:0x013f] A[DONT_GENERATE, DONT_INLINE]
      0x01c2: PHI (r2v11 java.lang.String) = (r2v7 java.lang.String), (r2v12 java.lang.String) binds: [B:87:0x01c0, B:61:0x013f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // c.d.b.a.e.a.f8
    public final void a(ir irVar, Map map) {
        String str;
        String str2;
        int[] iArr;
        ViewParent parent;
        byte b2;
        int i;
        byte b3;
        int iB;
        int i2;
        int iB2;
        int i3;
        String strValueOf;
        String str3;
        String str4;
        String str5;
        ir irVar2 = irVar;
        int iIntValue = f5997d.get((String) map.get("a")).intValue();
        int iH = 6;
        if (iIntValue != 5) {
            if (iIntValue != 7) {
                if (!this.f5998a.a()) {
                    this.f5998a.b(null);
                    return;
                }
                if (iIntValue == 1) {
                    of ofVar = this.f5999b;
                    synchronized (ofVar.k) {
                        if (ofVar.m == null) {
                            str = "Not an activity context. Cannot resize.";
                        } else if (ofVar.l.q() == null) {
                            str = "Webview is not yet available, size is not set.";
                        } else if (ofVar.l.q().d()) {
                            str = "Is interstitial. Cannot resize an interstitial.";
                        } else if (ofVar.l.M()) {
                            str = "Cannot resize an expanded banner.";
                        } else {
                            if (!TextUtils.isEmpty((CharSequence) map.get("width"))) {
                                c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
                                ofVar.j = c.d.b.a.a.v.b.g1.l((String) map.get("width"));
                            }
                            if (!TextUtils.isEmpty((CharSequence) map.get("height"))) {
                                c.d.b.a.a.v.b.g1 g1Var2 = c.d.b.a.a.v.u.B.f3184c;
                                ofVar.g = c.d.b.a.a.v.b.g1.l((String) map.get("height"));
                            }
                            if (!TextUtils.isEmpty((CharSequence) map.get("offsetX"))) {
                                c.d.b.a.a.v.b.g1 g1Var3 = c.d.b.a.a.v.u.B.f3184c;
                                ofVar.h = c.d.b.a.a.v.b.g1.l((String) map.get("offsetX"));
                            }
                            if (!TextUtils.isEmpty((CharSequence) map.get("offsetY"))) {
                                c.d.b.a.a.v.b.g1 g1Var4 = c.d.b.a.a.v.u.B.f3184c;
                                ofVar.i = c.d.b.a.a.v.b.g1.l((String) map.get("offsetY"));
                            }
                            if (!TextUtils.isEmpty((CharSequence) map.get("allowOffscreen"))) {
                                ofVar.f6464d = Boolean.parseBoolean((String) map.get("allowOffscreen"));
                            }
                            String str6 = (String) map.get("customClosePosition");
                            if (!TextUtils.isEmpty(str6)) {
                                ofVar.f6463c = str6;
                            }
                            if (ofVar.j < 0 || ofVar.g < 0) {
                                str = "Invalid width and height options. Cannot resize.";
                            } else {
                                Window window = ofVar.m.getWindow();
                                if (window == null || window.getDecorView() == null) {
                                    str = "Activity context is not ready, cannot get window or decor view.";
                                } else {
                                    c.d.b.a.a.v.b.g1 g1Var5 = c.d.b.a.a.v.u.B.f3184c;
                                    int[] iArrS = c.d.b.a.a.v.b.g1.s(ofVar.m);
                                    int[] iArrP = c.d.b.a.a.v.b.g1.p(ofVar.m);
                                    int i4 = iArrS[0];
                                    int i5 = iArrS[1];
                                    int i6 = ofVar.j;
                                    if (i6 < 50 || i6 > i4) {
                                        str2 = "Width is too small or too large.";
                                    } else {
                                        int i7 = ofVar.g;
                                        if (i7 < 50 || i7 > i5) {
                                            str2 = "Height is too small or too large.";
                                        } else {
                                            if (i7 == i5 && i6 == i4) {
                                                str2 = "Cannot resize to a full-screen ad.";
                                            } else if (ofVar.f6464d) {
                                                switch (ofVar.f6463c) {
                                                    case "center":
                                                        b3 = 2;
                                                        break;
                                                    case "top-left":
                                                        b3 = 0;
                                                        break;
                                                    case "bottom-left":
                                                        b3 = 3;
                                                        break;
                                                    case "bottom-right":
                                                        b3 = 5;
                                                        break;
                                                    case "bottom-center":
                                                        b3 = 4;
                                                        break;
                                                    case "top-center":
                                                        b3 = 1;
                                                        break;
                                                    default:
                                                        b3 = -1;
                                                        break;
                                                }
                                                if (b3 == 0) {
                                                    iB = ofVar.f6465e + ofVar.h;
                                                    i2 = ofVar.f;
                                                } else if (b3 != 1) {
                                                    if (b3 != 2) {
                                                        if (b3 == 3) {
                                                            iB = ofVar.f6465e + ofVar.h;
                                                            i3 = ofVar.f;
                                                        } else if (b3 == 4) {
                                                            iB = ((ofVar.f6465e + ofVar.h) + (i6 >> 1)) - 25;
                                                            i3 = ofVar.f;
                                                        } else if (b3 != 5) {
                                                            iB = c.a.a.a.a.b(ofVar.f6465e, ofVar.h, i6, -50);
                                                            i2 = ofVar.f;
                                                        } else {
                                                            iB = c.a.a.a.a.b(ofVar.f6465e, ofVar.h, i6, -50);
                                                            i3 = ofVar.f;
                                                        }
                                                        iB2 = c.a.a.a.a.b(i3, ofVar.i, i7, -50);
                                                    } else {
                                                        iB = ((ofVar.f6465e + ofVar.h) + (i6 >> 1)) - 25;
                                                        iB2 = ((ofVar.f + ofVar.i) + (i7 >> 1)) - 25;
                                                    }
                                                    if (iB >= 0 || iB + 50 > i4 || iB2 < iArrP[0] || iB2 + 50 > iArrP[1]) {
                                                        iArr = null;
                                                    } else {
                                                        iArr = new int[]{ofVar.f6465e + ofVar.h, ofVar.f + ofVar.i};
                                                    }
                                                } else {
                                                    iB = ((ofVar.f6465e + ofVar.h) + (i6 >> 1)) - 25;
                                                    i2 = ofVar.f;
                                                }
                                                iB2 = ofVar.i + i2;
                                                if (iB >= 0) {
                                                    iArr = null;
                                                } else {
                                                    iArr = null;
                                                }
                                            } else {
                                                int[] iArrS2 = c.d.b.a.a.v.b.g1.s(ofVar.m);
                                                int[] iArrP2 = c.d.b.a.a.v.b.g1.p(ofVar.m);
                                                int i8 = iArrS2[0];
                                                int i9 = ofVar.f6465e + ofVar.h;
                                                int i10 = ofVar.f + ofVar.i;
                                                if (i9 < 0) {
                                                    i9 = 0;
                                                } else {
                                                    int i11 = ofVar.j;
                                                    if (i9 + i11 > i8) {
                                                        i9 = i8 - i11;
                                                    }
                                                }
                                                int i12 = iArrP2[0];
                                                if (i10 < i12) {
                                                    i10 = i12;
                                                } else {
                                                    int i13 = ofVar.g;
                                                    int i14 = i10 + i13;
                                                    int i15 = iArrP2[1];
                                                    if (i14 > i15) {
                                                        i10 = i15 - i13;
                                                    }
                                                }
                                                iArr = new int[]{i9, i10};
                                            }
                                            if (iArr != null) {
                                                im imVar = ct2.j.f3976a;
                                                int iK = im.k(ofVar.m, ofVar.j);
                                                int iK2 = im.k(ofVar.m, ofVar.g);
                                                parent = ((View) ofVar.l).getParent();
                                                if (parent == null && (parent instanceof ViewGroup)) {
                                                    ViewGroup viewGroup = (ViewGroup) parent;
                                                    viewGroup.removeView((View) ofVar.l);
                                                    PopupWindow popupWindow = ofVar.r;
                                                    if (popupWindow == null) {
                                                        ofVar.t = viewGroup;
                                                        Object obj = ofVar.l;
                                                        ((View) obj).setDrawingCacheEnabled(true);
                                                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((View) obj).getDrawingCache());
                                                        ((View) obj).setDrawingCacheEnabled(false);
                                                        ImageView imageView = new ImageView(ofVar.m);
                                                        ofVar.o = imageView;
                                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                                        ofVar.n = ofVar.l.q();
                                                        ofVar.t.addView(ofVar.o);
                                                    } else {
                                                        popupWindow.dismiss();
                                                    }
                                                    RelativeLayout relativeLayout = new RelativeLayout(ofVar.m);
                                                    ofVar.s = relativeLayout;
                                                    relativeLayout.setBackgroundColor(0);
                                                    ofVar.s.setLayoutParams(new ViewGroup.LayoutParams(iK, iK2));
                                                    PopupWindow popupWindow2 = new PopupWindow((View) ofVar.s, iK, iK2, false);
                                                    ofVar.r = popupWindow2;
                                                    popupWindow2.setOutsideTouchable(true);
                                                    ofVar.r.setTouchable(true);
                                                    ofVar.r.setClippingEnabled(!ofVar.f6464d);
                                                    ofVar.s.addView((View) ofVar.l, -1, -1);
                                                    ofVar.p = new LinearLayout(ofVar.m);
                                                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(im.k(ofVar.m, 50), im.k(ofVar.m, 50));
                                                    switch (ofVar.f6463c) {
                                                        case "center":
                                                            b2 = 2;
                                                            break;
                                                        case "top-left":
                                                            b2 = 0;
                                                            break;
                                                        case "bottom-left":
                                                            b2 = 3;
                                                            break;
                                                        case "bottom-right":
                                                            b2 = 5;
                                                            break;
                                                        case "bottom-center":
                                                            b2 = 4;
                                                            break;
                                                        case "top-center":
                                                            b2 = 1;
                                                            break;
                                                        default:
                                                            b2 = -1;
                                                            break;
                                                    }
                                                    int i16 = 9;
                                                    if (b2 != 0) {
                                                        i = 14;
                                                        if (b2 == 1) {
                                                            layoutParams.addRule(10);
                                                        } else if (b2 != 2) {
                                                            if (b2 != 3) {
                                                                if (b2 != 4) {
                                                                    i16 = 11;
                                                                    if (b2 != 5) {
                                                                        layoutParams.addRule(10);
                                                                    }
                                                                    i = i16;
                                                                } else {
                                                                    layoutParams.addRule(12);
                                                                }
                                                            }
                                                            layoutParams.addRule(12);
                                                            i = i16;
                                                        } else {
                                                            layoutParams.addRule(13);
                                                        }
                                                        layoutParams.addRule(i);
                                                    } else {
                                                        layoutParams.addRule(10);
                                                        i = i16;
                                                        layoutParams.addRule(i);
                                                    }
                                                    ofVar.p.setOnClickListener(new nf(ofVar));
                                                    ofVar.p.setContentDescription("Close button");
                                                    ofVar.s.addView(ofVar.p, layoutParams);
                                                    try {
                                                        ofVar.r.showAtLocation(window.getDecorView(), 0, im.k(ofVar.m, iArr[0]), im.k(ofVar.m, iArr[1]));
                                                        int i17 = iArr[0];
                                                        int i18 = iArr[1];
                                                        fk0 fk0Var = ofVar.q;
                                                        if (fk0Var != null) {
                                                            fk0Var.f4579a.f4799b.K0(t50.f7411a);
                                                        }
                                                        ofVar.l.a0(ws.c(iK, iK2));
                                                        ofVar.c(iArr[0], iArr[1] - c.d.b.a.a.v.b.g1.p(ofVar.m)[0], ofVar.j, ofVar.g);
                                                        ofVar.d("resized");
                                                    } catch (RuntimeException e2) {
                                                        String strValueOf2 = String.valueOf(e2.getMessage());
                                                        ofVar.b(strValueOf2.length() != 0 ? "Cannot show popup window: ".concat(strValueOf2) : new String("Cannot show popup window: "));
                                                        ofVar.s.removeView((View) ofVar.l);
                                                        ViewGroup viewGroup2 = ofVar.t;
                                                        if (viewGroup2 != null) {
                                                            viewGroup2.removeView(ofVar.o);
                                                            ofVar.t.addView((View) ofVar.l);
                                                            ofVar.l.a0(ofVar.n);
                                                        }
                                                    }
                                                } else {
                                                    str = "Webview is detached, probably in the middle of a resize or expand.";
                                                }
                                            } else {
                                                str = "Resize location out of screen or close button is not visible.";
                                            }
                                        }
                                    }
                                    b.v.c.t1(str2);
                                    iArr = null;
                                    if (iArr != null) {
                                        im imVar2 = ct2.j.f3976a;
                                        int iK3 = im.k(ofVar.m, ofVar.j);
                                        int iK4 = im.k(ofVar.m, ofVar.g);
                                        parent = ((View) ofVar.l).getParent();
                                        if (parent == null) {
                                        }
                                        str = "Webview is detached, probably in the middle of a resize or expand.";
                                    } else {
                                        str = "Resize location out of screen or close button is not visible.";
                                    }
                                }
                            }
                        }
                        ofVar.b(str);
                    }
                    return;
                }
                if (iIntValue == 3) {
                    sf sfVar = new sf(irVar2, map);
                    Context context = sfVar.f7263d;
                    if (context == null) {
                        str4 = "Activity context is not available";
                    } else {
                        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
                        c.d.b.a.a.v.b.g1 g1Var6 = uVar.f3184c;
                        b.v.c.h(context, "Context can not be null");
                        if (((Boolean) b.v.c.o0(context, new f2())).booleanValue() && c.d.b.a.b.l.b.a(context).f3355a.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                            String str7 = sfVar.f7262c.get("iurl");
                            if (TextUtils.isEmpty(str7)) {
                                str4 = "Image url cannot be empty.";
                            } else if (URLUtil.isValidUrl(str7)) {
                                String lastPathSegment = Uri.parse(str7).getLastPathSegment();
                                if (!TextUtils.isEmpty(lastPathSegment) && lastPathSegment.matches("([^\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$)")) {
                                    Resources resourcesC = uVar.g.c();
                                    AlertDialog.Builder builder = new AlertDialog.Builder(sfVar.f7263d);
                                    builder.setTitle(resourcesC != null ? resourcesC.getString(R.string.s1) : "Save image");
                                    builder.setMessage(resourcesC != null ? resourcesC.getString(R.string.s2) : "Allow Ad to store image in Picture gallery?");
                                    builder.setPositiveButton(resourcesC != null ? resourcesC.getString(R.string.s3) : "Accept", new qf(sfVar, str7, lastPathSegment));
                                    builder.setNegativeButton(resourcesC != null ? resourcesC.getString(R.string.s4) : "Decline", new rf(sfVar));
                                    builder.create().show();
                                    return;
                                }
                                strValueOf = String.valueOf(lastPathSegment);
                                str3 = "Image type not recognized: ";
                                if (strValueOf.length() != 0) {
                                    str4 = str3.concat(strValueOf);
                                } else {
                                    str4 = new String("Image type not recognized: ");
                                }
                            } else {
                                strValueOf = String.valueOf(str7);
                                str3 = "Invalid image url: ";
                                if (strValueOf.length() != 0) {
                                    str4 = str3.concat(strValueOf);
                                } else {
                                    str4 = new String("Invalid image url: ");
                                }
                            }
                        } else {
                            str4 = "Feature is not supported by the device.";
                        }
                    }
                    sfVar.b(str4);
                    return;
                }
                if (iIntValue == 4) {
                    mf mfVar = new mf(irVar2, map);
                    Context context2 = mfVar.f6032d;
                    if (context2 == null) {
                        str5 = "Activity context is not available.";
                    } else {
                        c.d.b.a.a.v.u uVar2 = c.d.b.a.a.v.u.B;
                        c.d.b.a.a.v.b.g1 g1Var7 = uVar2.f3184c;
                        b.v.c.h(context2, "Context can not be null");
                        Intent type = new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.dir/event");
                        b.v.c.h(type, "Intent can not be null");
                        if (!context2.getPackageManager().queryIntentActivities(type, 0).isEmpty()) {
                            AlertDialog.Builder builder2 = new AlertDialog.Builder(mfVar.f6032d);
                            Resources resourcesC2 = uVar2.g.c();
                            builder2.setTitle(resourcesC2 != null ? resourcesC2.getString(R.string.s5) : "Create calendar event");
                            builder2.setMessage(resourcesC2 != null ? resourcesC2.getString(R.string.s6) : "Allow Ad to create a calendar event?");
                            builder2.setPositiveButton(resourcesC2 != null ? resourcesC2.getString(R.string.s3) : "Accept", new kf(mfVar));
                            builder2.setNegativeButton(resourcesC2 != null ? resourcesC2.getString(R.string.s4) : "Decline", new lf(mfVar));
                            builder2.create().show();
                            return;
                        }
                        str5 = "This feature is not available on the device.";
                    }
                    mfVar.b(str5);
                    return;
                }
                if (iIntValue != 5) {
                    if (iIntValue == 6) {
                        this.f5999b.f(true);
                        return;
                    } else if (iIntValue != 7) {
                        b.v.c.s1("Unknown MRAID command called.");
                        return;
                    }
                }
            }
            this.f6000c.f4579a.l.K0(s70.f7223a);
            return;
        }
        String str8 = (String) map.get("forceOrientation");
        boolean z = map.containsKey("allowOrientationChange") ? Boolean.parseBoolean((String) map.get("allowOrientationChange")) : true;
        if (irVar2 == null) {
            b.v.c.t1("AdWebView is null");
            return;
        }
        if ("portrait".equalsIgnoreCase(str8)) {
            iH = 7;
        } else if (!"landscape".equalsIgnoreCase(str8)) {
            iH = z ? -1 : c.d.b.a.a.v.u.B.f3186e.h();
        }
        irVar2.T(iH);
    }
}
