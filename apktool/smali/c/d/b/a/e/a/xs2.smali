.class public final Lc/d/b/a/e/a/xs2;
.super Lc/d/b/a/e/a/bt2;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/bt2<",
        "Lc/d/b/a/e/a/t;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lc/d/b/a/e/a/hs2;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lc/d/b/a/e/a/xc;

.field public final synthetic f:Lc/d/b/a/e/a/at2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/at2;Landroid/content/Context;Lc/d/b/a/e/a/hs2;Ljava/lang/String;Lc/d/b/a/e/a/xc;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/xs2;->f:Lc/d/b/a/e/a/at2;

    iput-object p2, p0, Lc/d/b/a/e/a/xs2;->b:Landroid/content/Context;

    iput-object p3, p0, Lc/d/b/a/e/a/xs2;->c:Lc/d/b/a/e/a/hs2;

    iput-object p4, p0, Lc/d/b/a/e/a/xs2;->d:Ljava/lang/String;

    iput-object p5, p0, Lc/d/b/a/e/a/xs2;->e:Lc/d/b/a/e/a/xc;

    invoke-direct {p0}, Lc/d/b/a/e/a/bt2;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/xs2;->b:Landroid/content/Context;

    const-string v1, "interstitial"

    invoke-static {v0, v1}, Lc/d/b/a/e/a/at2;->b(Landroid/content/Context;Ljava/lang/String;)V

    new-instance v0, Lc/d/b/a/e/a/v1;

    invoke-direct {v0}, Lc/d/b/a/e/a/v1;-><init>()V

    return-object v0
.end method

.method public final synthetic b()Ljava/lang/Object;
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/xs2;->f:Lc/d/b/a/e/a/at2;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/at2;->a:Lc/d/b/a/e/a/cs2;

    .line 2
    iget-object v2, p0, Lc/d/b/a/e/a/xs2;->b:Landroid/content/Context;

    iget-object v3, p0, Lc/d/b/a/e/a/xs2;->c:Lc/d/b/a/e/a/hs2;

    iget-object v4, p0, Lc/d/b/a/e/a/xs2;->d:Ljava/lang/String;

    iget-object v5, p0, Lc/d/b/a/e/a/xs2;->e:Lc/d/b/a/e/a/xc;

    const/4 v6, 0x2

    invoke-virtual/range {v1 .. v6}, Lc/d/b/a/e/a/cs2;->c(Landroid/content/Context;Lc/d/b/a/e/a/hs2;Ljava/lang/String;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/t;

    move-result-object v0

    return-object v0
.end method

.method public final c(Lc/d/b/a/e/a/b0;)Ljava/lang/Object;
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/xs2;->b:Landroid/content/Context;

    .line 1
    new-instance v2, Lc/d/b/a/c/b;

    invoke-direct {v2, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 2
    iget-object v3, p0, Lc/d/b/a/e/a/xs2;->c:Lc/d/b/a/e/a/hs2;

    iget-object v4, p0, Lc/d/b/a/e/a/xs2;->d:Ljava/lang/String;

    iget-object v5, p0, Lc/d/b/a/e/a/xs2;->e:Lc/d/b/a/e/a/xc;

    const v6, 0xc8a7ad0

    move-object v1, p1

    invoke-interface/range {v1 .. v6}, Lc/d/b/a/e/a/b0;->A1(Lc/d/b/a/c/a;Lc/d/b/a/e/a/hs2;Ljava/lang/String;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/t;

    move-result-object p1

    return-object p1
.end method
