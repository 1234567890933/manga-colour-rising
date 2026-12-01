.class public final Lc/d/b/a/e/a/vw;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/u40;


# instance fields
.field public final b:Lc/d/b/a/e/a/zf1;

.field public final c:Lc/d/b/a/e/a/hg1;

.field public final d:Lc/d/b/a/e/a/bl1;

.field public final e:Lc/d/b/a/e/a/el1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/el1;Lc/d/b/a/e/a/bl1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/vw;->c:Lc/d/b/a/e/a/hg1;

    iput-object p2, p0, Lc/d/b/a/e/a/vw;->e:Lc/d/b/a/e/a/el1;

    iput-object p3, p0, Lc/d/b/a/e/a/vw;->d:Lc/d/b/a/e/a/bl1;

    iget-object p1, p1, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object p1, p1, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    iput-object p1, p0, Lc/d/b/a/e/a/vw;->b:Lc/d/b/a/e/a/zf1;

    return-void
.end method


# virtual methods
.method public final Q(Lc/d/b/a/e/a/xr2;)V
    .locals 4

    iget-object p1, p0, Lc/d/b/a/e/a/vw;->e:Lc/d/b/a/e/a/el1;

    iget-object v0, p0, Lc/d/b/a/e/a/vw;->d:Lc/d/b/a/e/a/bl1;

    iget-object v1, p0, Lc/d/b/a/e/a/vw;->c:Lc/d/b/a/e/a/hg1;

    iget-object v2, p0, Lc/d/b/a/e/a/vw;->b:Lc/d/b/a/e/a/zf1;

    iget-object v2, v2, Lc/d/b/a/e/a/zf1;->a:Ljava/util/List;

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v3, v2}, Lc/d/b/a/e/a/bl1;->a(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/el1;->a(Ljava/util/List;)V

    return-void
.end method
