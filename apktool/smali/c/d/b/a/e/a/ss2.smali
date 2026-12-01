.class public final Lc/d/b/a/e/a/ss2;
.super Lc/d/b/a/e/a/bt2;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/bt2<",
        "Lc/d/b/a/e/a/ll;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lc/d/b/a/e/a/xc;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/xc;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ss2;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/ss2;->c:Lc/d/b/a/e/a/xc;

    invoke-direct {p0}, Lc/d/b/a/e/a/bt2;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final b()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/ss2;->b:Landroid/content/Context;

    .line 1
    new-instance v1, Lc/d/b/a/c/b;

    invoke-direct {v1, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 2
    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ss2;->b:Landroid/content/Context;

    const-string v2, "com.google.android.gms.ads.DynamiteSignalGeneratorCreatorImpl"

    sget-object v3, Lc/d/b/a/e/a/rs2;->a:Lc/d/b/a/e/a/qm;

    invoke-static {v0, v2, v3}, Lb/v/c;->n0(Landroid/content/Context;Ljava/lang/String;Lc/d/b/a/e/a/qm;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ol;

    iget-object v2, p0, Lc/d/b/a/e/a/ss2;->c:Lc/d/b/a/e/a/xc;

    const v3, 0xc8a7ad0

    invoke-interface {v0, v1, v2, v3}, Lc/d/b/a/e/a/ol;->d0(Lc/d/b/a/c/a;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/ll;

    move-result-object v0
    :try_end_0
    .catch Lc/d/b/a/e/a/rm; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public final c(Lc/d/b/a/e/a/b0;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/ss2;->b:Landroid/content/Context;

    .line 1
    new-instance v1, Lc/d/b/a/c/b;

    invoke-direct {v1, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/ss2;->c:Lc/d/b/a/e/a/xc;

    const v2, 0xc8a7ad0

    invoke-interface {p1, v1, v0, v2}, Lc/d/b/a/e/a/b0;->w1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/ll;

    move-result-object p1

    return-object p1
.end method
