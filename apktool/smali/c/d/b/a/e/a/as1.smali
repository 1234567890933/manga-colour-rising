.class public final Lc/d/b/a/e/a/as1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/hq1;

.field public final synthetic c:Lc/d/b/a/e/a/bs1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/bs1;Lc/d/b/a/e/a/hq1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/as1;->c:Lc/d/b/a/e/a/bs1;

    iput-object p2, p0, Lc/d/b/a/e/a/as1;->b:Lc/d/b/a/e/a/hq1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/as1;->c:Lc/d/b/a/e/a/bs1;

    iget-object v1, p0, Lc/d/b/a/e/a/as1;->b:Lc/d/b/a/e/a/hq1;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/bs1;->D(Lc/d/b/a/e/a/bs1;Lc/d/b/a/e/a/hq1;)V

    return-void
.end method
