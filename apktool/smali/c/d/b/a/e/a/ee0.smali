.class public final Lc/d/b/a/e/a/ee0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/gl2;


# instance fields
.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lc/d/b/a/e/a/fe0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/fe0;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ee0;->c:Lc/d/b/a/e/a/fe0;

    iput-object p2, p0, Lc/d/b/a/e/a/ee0;->b:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final Y(Lc/d/b/a/e/a/fl2;)V
    .locals 4

    iget-boolean p1, p1, Lc/d/b/a/e/a/fl2;->j:Z

    if-eqz p1, :cond_0

    iget-object p1, p0, Lc/d/b/a/e/a/ee0;->c:Lc/d/b/a/e/a/fe0;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/fe0;->C:Ljava/util/Map;

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/ee0;->b:Ljava/lang/String;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, Lc/d/b/a/e/a/ee0;->c:Lc/d/b/a/e/a/fe0;

    .line 3
    iget-object v0, p1, Lc/d/b/a/e/a/fe0;->t:Lc/d/b/a/e/a/eg0;

    .line 4
    invoke-interface {v0}, Lc/d/b/a/e/a/eg0;->T1()Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, Lc/d/b/a/e/a/ee0;->c:Lc/d/b/a/e/a/fe0;

    .line 5
    iget-object v1, v1, Lc/d/b/a/e/a/fe0;->t:Lc/d/b/a/e/a/eg0;

    .line 6
    invoke-interface {v1}, Lc/d/b/a/e/a/eg0;->h()Ljava/util/Map;

    move-result-object v1

    iget-object v2, p0, Lc/d/b/a/e/a/ee0;->c:Lc/d/b/a/e/a/fe0;

    .line 7
    iget-object v2, v2, Lc/d/b/a/e/a/fe0;->t:Lc/d/b/a/e/a/eg0;

    .line 8
    invoke-interface {v2}, Lc/d/b/a/e/a/eg0;->j()Ljava/util/Map;

    move-result-object v2

    const/4 v3, 0x1

    invoke-virtual {p1, v0, v1, v2, v3}, Lc/d/b/a/e/a/fe0;->m(Landroid/view/View;Ljava/util/Map;Ljava/util/Map;Z)V

    :cond_0
    return-void
.end method
