.class public final Lc/d/b/a/e/a/su;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:Ljava/lang/Long;

.field public b:Ljava/lang/String;

.field public final synthetic c:Lc/d/b/a/e/a/uu;


# direct methods
.method public synthetic constructor <init>(Lc/d/b/a/e/a/uu;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/su;->c:Lc/d/b/a/e/a/uu;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lc/d/b/a/e/a/tu;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/su;->a:Ljava/lang/Long;

    const-class v1, Ljava/lang/Long;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/wh1;->T0(Ljava/lang/Object;Ljava/lang/Class;)V

    iget-object v0, p0, Lc/d/b/a/e/a/su;->b:Ljava/lang/String;

    const-class v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/wh1;->T0(Ljava/lang/Object;Ljava/lang/Class;)V

    new-instance v0, Lc/d/b/a/e/a/tu;

    iget-object v1, p0, Lc/d/b/a/e/a/su;->c:Lc/d/b/a/e/a/uu;

    iget-object v2, p0, Lc/d/b/a/e/a/su;->a:Ljava/lang/Long;

    iget-object v3, p0, Lc/d/b/a/e/a/su;->b:Ljava/lang/String;

    invoke-direct {v0, v1, v2, v3}, Lc/d/b/a/e/a/tu;-><init>(Lc/d/b/a/e/a/uu;Ljava/lang/Long;Ljava/lang/String;)V

    return-object v0
.end method
