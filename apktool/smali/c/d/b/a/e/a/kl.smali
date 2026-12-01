.class public abstract Lc/d/b/a/e/a/kl;
.super Lc/d/b/a/e/a/uc2;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ll;


# static fields
.field public static final synthetic b:I


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.ads.internal.signals.ISignalGenerator"

    invoke-direct {p0, v0}, Lc/d/b/a/e/a/uc2;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C3(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 8

    const/4 p4, 0x0

    const-string v0, ""

    const-string v1, "Asset view map is empty."

    const-string v2, "The updating URL feature is not enabled."

    const/4 v3, 0x1

    const/4 v4, 0x0

    packed-switch p1, :pswitch_data_0

    return p4

    :pswitch_0
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/a/z/a/r;

    .line 1
    sget-object p4, Lc/d/b/a/e/a/w2;->v5:Lc/d/b/a/e/a/o2;

    .line 2
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 3
    invoke-virtual {v0, p4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/Boolean;

    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p4

    if-nez p4, :cond_0

    goto/16 :goto_3

    :cond_0
    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/webkit/WebView;

    if-nez p1, :cond_1

    const-string p1, "The webView cannot be null."

    invoke-static {p1}, Lb/v/c;->n1(Ljava/lang/String;)V

    goto/16 :goto_3

    :cond_1
    iget-object p4, p2, Lc/d/b/a/a/z/a/r;->m:Ljava/util/Set;

    invoke-interface {p4, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_2

    const-string p1, "This webview has already been registered."

    invoke-static {p1}, Lb/v/c;->s1(Ljava/lang/String;)V

    goto/16 :goto_3

    :cond_2
    iget-object p2, p2, Lc/d/b/a/a/z/a/r;->m:Ljava/util/Set;

    invoke-interface {p2, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    new-instance p2, Lc/d/b/a/a/z/a/a;

    invoke-direct {p2, p1}, Lc/d/b/a/a/z/a/a;-><init>(Landroid/webkit/WebView;)V

    const-string p4, "gmaSdk"

    invoke-virtual {p1, p2, p4}, Landroid/webkit/WebView;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    goto/16 :goto_3

    .line 4
    :pswitch_1
    sget-object p1, Lc/d/b/a/e/a/dh;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/dh;

    move-object p2, p0

    check-cast p2, Lc/d/b/a/a/z/a/r;

    .line 5
    iput-object p1, p2, Lc/d/b/a/a/z/a/r;->j:Lc/d/b/a/e/a/dh;

    iget-object p1, p2, Lc/d/b/a/a/z/a/r;->g:Lc/d/b/a/e/a/ah1;

    invoke-virtual {p1, v3}, Lc/d/b/a/e/a/ah1;->a(I)V

    goto/16 :goto_3

    .line 6
    :pswitch_2
    sget-object p1, Landroid/net/Uri;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-virtual {p2, p1}, Landroid/os/Parcel;->createTypedArrayList(Landroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v4

    invoke-static {v4}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object v4

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p2

    invoke-static {p2}, Lc/d/b/a/e/a/yg;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/zg;

    move-result-object p2

    move-object v5, p0

    check-cast v5, Lc/d/b/a/a/z/a/r;

    .line 7
    :try_start_0
    sget-object v6, Lc/d/b/a/e/a/w2;->p4:Lc/d/b/a/e/a/o2;

    .line 8
    sget-object v7, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v7, v7, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 9
    invoke-virtual {v7, v6}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-nez v6, :cond_3

    invoke-interface {p2, v2}, Lc/d/b/a/e/a/zg;->E(Ljava/lang/String;)V

    goto/16 :goto_3

    :cond_3
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    if-eq v2, v3, :cond_4

    const-string p1, "There should be only 1 click URL."

    invoke-interface {p2, p1}, Lc/d/b/a/e/a/zg;->E(Ljava/lang/String;)V

    goto/16 :goto_3

    :cond_4
    invoke-interface {p1, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Landroid/net/Uri;

    sget-object v2, Lc/d/b/a/a/z/a/r;->n:Ljava/util/List;

    sget-object v6, Lc/d/b/a/a/z/a/r;->o:Ljava/util/List;

    invoke-static {p4, v2, v6}, Lc/d/b/a/a/z/a/r;->D3(Landroid/net/Uri;Ljava/util/List;Ljava/util/List;)Z

    move-result v2

    if-nez v2, :cond_5

    invoke-static {p4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result v1

    add-int/lit8 v1, v1, 0x12

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v1, "Not a Google URL: "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-static {p4}, Lb/v/c;->t1(Ljava/lang/String;)V

    invoke-interface {p2, p1}, Lc/d/b/a/e/a/zg;->I2(Ljava/util/List;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_3

    :cond_5
    iget-object p1, v5, Lc/d/b/a/a/z/a/r;->h:Lc/d/b/a/e/a/dt1;

    new-instance v0, Lc/d/b/a/a/z/a/g;

    invoke-direct {v0, v5, p4, v4}, Lc/d/b/a/a/z/a/g;-><init>(Lc/d/b/a/a/z/a/r;Landroid/net/Uri;Lc/d/b/a/c/a;)V

    invoke-interface {p1, v0}, Lc/d/b/a/e/a/dt1;->d(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    invoke-virtual {v5}, Lc/d/b/a/a/z/a/r;->q()Z

    move-result p4

    if-eqz p4, :cond_6

    new-instance p4, Lc/d/b/a/a/z/a/h;

    invoke-direct {p4, v5}, Lc/d/b/a/a/z/a/h;-><init>(Lc/d/b/a/a/z/a/r;)V

    iget-object v0, v5, Lc/d/b/a/a/z/a/r;->h:Lc/d/b/a/e/a/dt1;

    invoke-static {p1, p4, v0}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    goto :goto_0

    :cond_6
    invoke-static {v1}, Lb/v/c;->s1(Ljava/lang/String;)V

    :goto_0
    new-instance p4, Lc/d/b/a/a/z/a/q;

    invoke-direct {p4, p2}, Lc/d/b/a/a/z/a/q;-><init>(Lc/d/b/a/e/a/zg;)V

    iget-object p2, v5, Lc/d/b/a/a/z/a/r;->c:Lc/d/b/a/e/a/ct;

    invoke-virtual {p2}, Lc/d/b/a/e/a/ct;->f()Ljava/util/concurrent/Executor;

    move-result-object p2

    .line 10
    new-instance v0, Lc/d/b/a/e/a/vs1;

    invoke-direct {v0, p1, p4}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-interface {p1, v0, p2}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    goto/16 :goto_3

    :catch_0
    move-exception p1

    .line 11
    invoke-static {v0, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto/16 :goto_3

    .line 12
    :pswitch_3
    sget-object p1, Landroid/net/Uri;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-virtual {p2, p1}, Landroid/os/Parcel;->createTypedArrayList(Landroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p4

    invoke-static {p4}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p4

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p2

    invoke-static {p2}, Lc/d/b/a/e/a/yg;->D3(Landroid/os/IBinder;)Lc/d/b/a/e/a/zg;

    move-result-object p2

    move-object v4, p0

    check-cast v4, Lc/d/b/a/a/z/a/r;

    .line 13
    sget-object v5, Lc/d/b/a/e/a/w2;->p4:Lc/d/b/a/e/a/o2;

    .line 14
    sget-object v6, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v6, v6, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 15
    invoke-virtual {v6, v5}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-nez v5, :cond_7

    :try_start_1
    invoke-interface {p2, v2}, Lc/d/b/a/e/a/zg;->E(Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    goto/16 :goto_3

    :catch_1
    move-exception p1

    invoke-static {v0, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto/16 :goto_3

    :cond_7
    iget-object v0, v4, Lc/d/b/a/a/z/a/r;->h:Lc/d/b/a/e/a/dt1;

    new-instance v2, Lc/d/b/a/a/z/a/e;

    invoke-direct {v2, v4, p1, p4}, Lc/d/b/a/a/z/a/e;-><init>(Lc/d/b/a/a/z/a/r;Ljava/util/List;Lc/d/b/a/c/a;)V

    invoke-interface {v0, v2}, Lc/d/b/a/e/a/dt1;->d(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    invoke-virtual {v4}, Lc/d/b/a/a/z/a/r;->q()Z

    move-result p4

    if-eqz p4, :cond_8

    new-instance p4, Lc/d/b/a/a/z/a/f;

    invoke-direct {p4, v4}, Lc/d/b/a/a/z/a/f;-><init>(Lc/d/b/a/a/z/a/r;)V

    iget-object v0, v4, Lc/d/b/a/a/z/a/r;->h:Lc/d/b/a/e/a/dt1;

    invoke-static {p1, p4, v0}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    goto :goto_1

    :cond_8
    invoke-static {v1}, Lb/v/c;->s1(Ljava/lang/String;)V

    :goto_1
    new-instance p4, Lc/d/b/a/a/z/a/p;

    invoke-direct {p4, p2}, Lc/d/b/a/a/z/a/p;-><init>(Lc/d/b/a/e/a/zg;)V

    iget-object p2, v4, Lc/d/b/a/a/z/a/r;->c:Lc/d/b/a/e/a/ct;

    invoke-virtual {p2}, Lc/d/b/a/e/a/ct;->f()Ljava/util/concurrent/Executor;

    move-result-object p2

    .line 16
    new-instance v0, Lc/d/b/a/e/a/vs1;

    invoke-direct {v0, p1, p4}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-interface {p1, v0, p2}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    goto :goto_3

    .line 17
    :pswitch_4
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    :pswitch_5
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    invoke-static {p3, v4}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    goto/16 :goto_5

    :pswitch_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    move-object p2, p0

    check-cast p2, Lc/d/b/a/a/z/a/r;

    .line 18
    sget-object p4, Lc/d/b/a/e/a/w2;->p4:Lc/d/b/a/e/a/o2;

    .line 19
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 20
    invoke-virtual {v0, p4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/Boolean;

    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p4

    if-nez p4, :cond_9

    goto :goto_3

    :cond_9
    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/MotionEvent;

    iget-object p4, p2, Lc/d/b/a/a/z/a/r;->j:Lc/d/b/a/e/a/dh;

    if-nez p4, :cond_a

    goto :goto_2

    :cond_a
    iget-object v4, p4, Lc/d/b/a/e/a/dh;->b:Landroid/view/View;

    :goto_2
    invoke-static {p1, v4}, Lb/v/c;->r1(Landroid/view/MotionEvent;Landroid/view/View;)Landroid/graphics/Point;

    move-result-object p4

    iput-object p4, p2, Lc/d/b/a/a/z/a/r;->k:Landroid/graphics/Point;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result p4

    if-nez p4, :cond_b

    iget-object p4, p2, Lc/d/b/a/a/z/a/r;->k:Landroid/graphics/Point;

    iput-object p4, p2, Lc/d/b/a/a/z/a/r;->l:Landroid/graphics/Point;

    :cond_b
    invoke-static {p1}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    move-result-object p1

    iget-object p4, p2, Lc/d/b/a/a/z/a/r;->k:Landroid/graphics/Point;

    iget v0, p4, Landroid/graphics/Point;->x:I

    int-to-float v0, v0

    iget p4, p4, Landroid/graphics/Point;->y:I

    int-to-float p4, p4

    invoke-virtual {p1, v0, p4}, Landroid/view/MotionEvent;->setLocation(FF)V

    iget-object p2, p2, Lc/d/b/a/a/z/a/r;->e:Lc/d/b/a/e/a/ga2;

    .line 21
    iget-object p2, p2, Lc/d/b/a/e/a/ga2;->b:Lc/d/b/a/e/a/b82;

    invoke-interface {p2, p1}, Lc/d/b/a/e/a/b82;->g(Landroid/view/MotionEvent;)V

    .line 22
    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    .line 23
    :goto_3
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    goto :goto_5

    :pswitch_7
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/c/a$a;->h0(Landroid/os/IBinder;)Lc/d/b/a/c/a;

    move-result-object p1

    sget-object p4, Lc/d/b/a/e/a/pl;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p4}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p4

    check-cast p4, Lc/d/b/a/e/a/pl;

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object p2

    if-nez p2, :cond_c

    goto :goto_4

    :cond_c
    const-string v0, "com.google.android.gms.ads.internal.signals.ISignalCallback"

    invoke-interface {p2, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    instance-of v1, v0, Lc/d/b/a/e/a/gl;

    if-eqz v1, :cond_d

    move-object v4, v0

    check-cast v4, Lc/d/b/a/e/a/gl;

    goto :goto_4

    :cond_d
    new-instance v4, Lc/d/b/a/e/a/el;

    invoke-direct {v4, p2}, Lc/d/b/a/e/a/el;-><init>(Landroid/os/IBinder;)V

    :goto_4
    move-object p2, p0

    check-cast p2, Lc/d/b/a/a/z/a/r;

    invoke-virtual {p2, p1, p4, v4}, Lc/d/b/a/a/z/a/r;->O1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/pl;Lc/d/b/a/e/a/gl;)V

    goto :goto_3

    :goto_5
    return v3

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_4
        :pswitch_5
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
