.class public final synthetic Lc/d/b/a/e/a/jr;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/pr;

.field public final c:Landroid/view/View;

.field public final d:Lc/d/b/a/e/a/yj;

.field public final e:I


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/pr;Landroid/view/View;Lc/d/b/a/e/a/yj;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/jr;->b:Lc/d/b/a/e/a/pr;

    iput-object p2, p0, Lc/d/b/a/e/a/jr;->c:Landroid/view/View;

    iput-object p3, p0, Lc/d/b/a/e/a/jr;->d:Lc/d/b/a/e/a/yj;

    iput p4, p0, Lc/d/b/a/e/a/jr;->e:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/jr;->b:Lc/d/b/a/e/a/pr;

    iget-object v1, p0, Lc/d/b/a/e/a/jr;->c:Landroid/view/View;

    iget-object v2, p0, Lc/d/b/a/e/a/jr;->d:Lc/d/b/a/e/a/yj;

    iget v3, p0, Lc/d/b/a/e/a/jr;->e:I

    add-int/lit8 v3, v3, -0x1

    .line 1
    invoke-virtual {v0, v1, v2, v3}, Lc/d/b/a/e/a/pr;->c(Landroid/view/View;Lc/d/b/a/e/a/yj;I)V

    return-void
.end method
