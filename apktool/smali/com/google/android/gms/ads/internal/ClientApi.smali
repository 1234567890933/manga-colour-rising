.class public Lcom/google/android/gms/ads/internal/ClientApi;
.super Lc/d/b/a/e/a/a0;
.source ""


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/a/a0;-><init>()V

    return-void
.end method


# virtual methods
.method public final A1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/hs2;Ljava/lang/String;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/t;
    .locals 0

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    invoke-static {p1, p4, p5}, Lc/d/b/a/e/a/ct;->c(Landroid/content/Context;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/ct;

    move-result-object p4

    invoke-virtual {p4}, Lc/d/b/a/e/a/ct;->r()Lc/d/b/a/e/a/yu;

    move-result-object p4

    .line 1
    invoke-static {p4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p4, Lc/d/b/a/e/a/yu;->a:Landroid/content/Context;

    .line 2
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p2, p4, Lc/d/b/a/e/a/yu;->c:Lc/d/b/a/e/a/hs2;

    .line 3
    invoke-static {p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p3, p4, Lc/d/b/a/e/a/yu;->b:Ljava/lang/String;

    .line 4
    invoke-virtual {p4}, Lc/d/b/a/e/a/yu;->a()Lc/d/b/a/e/a/zu;

    move-result-object p1

    .line 5
    iget-object p1, p1, Lc/d/b/a/e/a/zu;->g:Lc/d/b/a/e/a/w92;

    invoke-interface {p1}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/u21;

    return-object p1
.end method

.method public final H0(Lc/d/b/a/c/a;Lc/d/b/a/e/a/hs2;Ljava/lang/String;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/t;
    .locals 14

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    move-object/from16 v1, p4

    move/from16 v2, p5

    invoke-static {v0, v1, v2}, Lc/d/b/a/e/a/ct;->c(Landroid/content/Context;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/ct;

    move-result-object v1

    invoke-virtual {v1}, Lc/d/b/a/e/a/ct;->m()Lc/d/b/a/e/a/qu;

    move-result-object v1

    .line 1
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v0, v1, Lc/d/b/a/e/a/qu;->a:Landroid/content/Context;

    .line 2
    invoke-static/range {p2 .. p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v0, p2

    iput-object v0, v1, Lc/d/b/a/e/a/qu;->c:Lc/d/b/a/e/a/hs2;

    .line 3
    invoke-static/range {p3 .. p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v0, p3

    iput-object v0, v1, Lc/d/b/a/e/a/qu;->b:Ljava/lang/String;

    .line 4
    iget-object v0, v1, Lc/d/b/a/e/a/qu;->a:Landroid/content/Context;

    const-class v2, Landroid/content/Context;

    invoke-static {v0, v2}, Lc/d/b/a/e/a/wh1;->T0(Ljava/lang/Object;Ljava/lang/Class;)V

    iget-object v0, v1, Lc/d/b/a/e/a/qu;->b:Ljava/lang/String;

    const-class v2, Ljava/lang/String;

    invoke-static {v0, v2}, Lc/d/b/a/e/a/wh1;->T0(Ljava/lang/Object;Ljava/lang/Class;)V

    iget-object v0, v1, Lc/d/b/a/e/a/qu;->c:Lc/d/b/a/e/a/hs2;

    const-class v2, Lc/d/b/a/e/a/hs2;

    invoke-static {v0, v2}, Lc/d/b/a/e/a/wh1;->T0(Ljava/lang/Object;Ljava/lang/Class;)V

    iget-object v0, v1, Lc/d/b/a/e/a/qu;->d:Lc/d/b/a/e/a/hv;

    iget-object v3, v1, Lc/d/b/a/e/a/qu;->a:Landroid/content/Context;

    iget-object v5, v1, Lc/d/b/a/e/a/qu;->b:Ljava/lang/String;

    iget-object v4, v1, Lc/d/b/a/e/a/qu;->c:Lc/d/b/a/e/a/hs2;

    .line 5
    new-instance v7, Lc/d/b/a/e/a/r92;

    const-string v1, "instance cannot be null"

    .line 6
    invoke-static {v3, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    invoke-direct {v7, v3}, Lc/d/b/a/e/a/r92;-><init>(Ljava/lang/Object;)V

    new-instance v9, Lc/d/b/a/e/a/r92;

    .line 8
    invoke-static {v4, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    invoke-direct {v9, v4}, Lc/d/b/a/e/a/r92;-><init>(Ljava/lang/Object;)V

    .line 10
    iget-object v1, v0, Lc/d/b/a/e/a/hv;->n:Lc/d/b/a/e/a/w92;

    .line 11
    new-instance v2, Lc/d/b/a/e/a/n21;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/n21;-><init>(Lc/d/b/a/e/a/w92;)V

    .line 12
    sget-object v1, Lc/d/b/a/e/a/p92;->c:Ljava/lang/Object;

    instance-of v1, v2, Lc/d/b/a/e/a/p92;

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Lc/d/b/a/e/a/p92;

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/p92;-><init>(Lc/d/b/a/e/a/w92;)V

    move-object v2, v1

    .line 13
    :goto_0
    sget-object v1, Lc/d/b/a/e/a/r21;->a:Lc/d/b/a/e/a/s21;

    .line 14
    instance-of v6, v1, Lc/d/b/a/e/a/p92;

    if-eqz v6, :cond_1

    move-object v12, v1

    goto :goto_1

    :cond_1
    new-instance v6, Lc/d/b/a/e/a/p92;

    invoke-direct {v6, v1}, Lc/d/b/a/e/a/p92;-><init>(Lc/d/b/a/e/a/w92;)V

    move-object v12, v6

    .line 15
    :goto_1
    iget-object v8, v0, Lc/d/b/a/e/a/hv;->o:Lc/d/b/a/e/a/w92;

    .line 16
    iget-object v10, v0, Lc/d/b/a/e/a/hv;->M:Lc/d/b/a/e/a/w92;

    .line 17
    sget-object v13, Lc/d/b/a/e/a/ng1;->a:Lc/d/b/a/e/a/og1;

    new-instance v0, Lc/d/b/a/e/a/nc1;

    move-object v6, v0

    move-object v11, v2

    invoke-direct/range {v6 .. v13}, Lc/d/b/a/e/a/nc1;-><init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/w92;)V

    .line 18
    instance-of v1, v0, Lc/d/b/a/e/a/p92;

    if-eqz v1, :cond_2

    goto :goto_2

    :cond_2
    new-instance v1, Lc/d/b/a/e/a/p92;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/p92;-><init>(Lc/d/b/a/e/a/w92;)V

    move-object v0, v1

    .line 19
    :goto_2
    new-instance v1, Lc/d/b/a/e/a/t11;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Lc/d/b/a/e/a/mc1;

    invoke-interface {v2}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Lc/d/b/a/e/a/m21;

    move-object v2, v1

    invoke-direct/range {v2 .. v7}, Lc/d/b/a/e/a/t11;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/hs2;Ljava/lang/String;Lc/d/b/a/e/a/mc1;Lc/d/b/a/e/a/m21;)V

    return-object v1
.end method

.method public final M(Lc/d/b/a/c/a;)Lc/d/b/a/e/a/og;
    .locals 3

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-static {v0}, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->t(Landroid/content/Intent;)Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance v0, Lc/d/b/a/a/v/a/v;

    invoke-direct {v0, p1}, Lc/d/b/a/a/v/a/v;-><init>(Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    iget v1, v0, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;->l:I

    const/4 v2, 0x1

    if-eq v1, v2, :cond_5

    const/4 v2, 0x2

    if-eq v1, v2, :cond_4

    const/4 v2, 0x3

    if-eq v1, v2, :cond_3

    const/4 v2, 0x4

    if-eq v1, v2, :cond_2

    const/4 v0, 0x5

    if-eq v1, v0, :cond_1

    new-instance v0, Lc/d/b/a/a/v/a/v;

    invoke-direct {v0, p1}, Lc/d/b/a/a/v/a/v;-><init>(Landroid/app/Activity;)V

    goto :goto_0

    :cond_1
    new-instance v0, Lc/d/b/a/a/v/a/b0;

    invoke-direct {v0, p1}, Lc/d/b/a/a/v/a/b0;-><init>(Landroid/app/Activity;)V

    goto :goto_0

    :cond_2
    new-instance v1, Lc/d/b/a/a/v/a/x;

    invoke-direct {v1, p1, v0}, Lc/d/b/a/a/v/a/x;-><init>(Landroid/app/Activity;Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;)V

    move-object v0, v1

    goto :goto_0

    :cond_3
    new-instance v0, Lc/d/b/a/a/v/a/d;

    invoke-direct {v0, p1}, Lc/d/b/a/a/v/a/d;-><init>(Landroid/app/Activity;)V

    goto :goto_0

    :cond_4
    new-instance v0, Lc/d/b/a/a/v/a/c;

    invoke-direct {v0, p1}, Lc/d/b/a/a/v/a/c;-><init>(Landroid/app/Activity;)V

    goto :goto_0

    :cond_5
    new-instance v0, Lc/d/b/a/a/v/a/u;

    invoke-direct {v0, p1}, Lc/d/b/a/a/v/a/u;-><init>(Landroid/app/Activity;)V

    :goto_0
    return-object v0
.end method

.method public final N0(Lc/d/b/a/c/a;Lc/d/b/a/e/a/hs2;Ljava/lang/String;I)Lc/d/b/a/e/a/t;
    .locals 7

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    new-instance v6, Lc/d/b/a/e/a/tm;

    const v1, 0xc8a7ad0

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, v6

    move v2, p4

    .line 1
    invoke-direct/range {v0 .. v5}, Lc/d/b/a/e/a/tm;-><init>(IIZZZ)V

    .line 2
    new-instance p4, Lc/d/b/a/a/v/t;

    invoke-direct {p4, p1, p2, p3, v6}, Lc/d/b/a/a/v/t;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/hs2;Ljava/lang/String;Lc/d/b/a/e/a/tm;)V

    return-object p4
.end method

.method public final V0(Lc/d/b/a/c/a;Ljava/lang/String;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/p;
    .locals 0

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    invoke-static {p1, p3, p4}, Lc/d/b/a/e/a/ct;->c(Landroid/content/Context;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/ct;

    move-result-object p3

    new-instance p4, Lc/d/b/a/e/a/q11;

    invoke-direct {p4, p3, p1, p2}, Lc/d/b/a/e/a/q11;-><init>(Lc/d/b/a/e/a/ct;Landroid/content/Context;Ljava/lang/String;)V

    return-object p4
.end method

.method public final g2(Lc/d/b/a/c/a;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/bg;
    .locals 0

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    invoke-static {p1, p2, p3}, Lc/d/b/a/e/a/ct;->c(Landroid/content/Context;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/ct;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/ct;->x()Lc/d/b/a/e/a/dv0;

    move-result-object p1

    return-object p1
.end method

.method public final w0(Lc/d/b/a/c/a;Lc/d/b/a/c/a;)Lc/d/b/a/e/a/p5;
    .locals 2

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/widget/FrameLayout;

    invoke-static {p2}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/widget/FrameLayout;

    new-instance v0, Lc/d/b/a/e/a/ff0;

    const v1, 0xc8a7ad0

    invoke-direct {v0, p1, p2, v1}, Lc/d/b/a/e/a/ff0;-><init>(Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;I)V

    return-object v0
.end method

.method public final w1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/ll;
    .locals 0

    invoke-static {p1}, Lc/d/b/a/c/b;->J1(Lc/d/b/a/c/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    invoke-static {p1, p2, p3}, Lc/d/b/a/e/a/ct;->c(Landroid/content/Context;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/ct;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/ct;->w()Lc/d/b/a/a/z/a/r;

    move-result-object p1

    return-object p1
.end method
