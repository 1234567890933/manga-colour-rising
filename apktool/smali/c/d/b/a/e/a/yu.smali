.class public final Lc/d/b/a/e/a/yu;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:Landroid/content/Context;

.field public b:Ljava/lang/String;

.field public c:Lc/d/b/a/e/a/hs2;

.field public final synthetic d:Lc/d/b/a/e/a/hv;


# direct methods
.method public synthetic constructor <init>(Lc/d/b/a/e/a/hv;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/yu;->d:Lc/d/b/a/e/a/hv;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lc/d/b/a/e/a/zu;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/yu;->a:Landroid/content/Context;

    const-class v1, Landroid/content/Context;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/wh1;->T0(Ljava/lang/Object;Ljava/lang/Class;)V

    iget-object v0, p0, Lc/d/b/a/e/a/yu;->b:Ljava/lang/String;

    const-class v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/wh1;->T0(Ljava/lang/Object;Ljava/lang/Class;)V

    iget-object v0, p0, Lc/d/b/a/e/a/yu;->c:Lc/d/b/a/e/a/hs2;

    const-class v1, Lc/d/b/a/e/a/hs2;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/wh1;->T0(Ljava/lang/Object;Ljava/lang/Class;)V

    new-instance v0, Lc/d/b/a/e/a/zu;

    iget-object v1, p0, Lc/d/b/a/e/a/yu;->d:Lc/d/b/a/e/a/hv;

    iget-object v2, p0, Lc/d/b/a/e/a/yu;->a:Landroid/content/Context;

    iget-object v3, p0, Lc/d/b/a/e/a/yu;->b:Ljava/lang/String;

    iget-object v4, p0, Lc/d/b/a/e/a/yu;->c:Lc/d/b/a/e/a/hs2;

    invoke-direct {v0, v1, v2, v3, v4}, Lc/d/b/a/e/a/zu;-><init>(Lc/d/b/a/e/a/hv;Landroid/content/Context;Ljava/lang/String;Lc/d/b/a/e/a/hs2;)V

    return-object v0
.end method
