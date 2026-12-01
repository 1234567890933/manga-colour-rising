.class public Lb/m/b/p0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lb/m/b/m;

.field public final synthetic c:Lb/m/b/m;

.field public final synthetic d:Z

.field public final synthetic e:Lb/f/a;

.field public final synthetic f:Landroid/view/View;

.field public final synthetic g:Lb/m/b/t0;

.field public final synthetic h:Landroid/graphics/Rect;


# direct methods
.method public constructor <init>(Lb/m/b/m;Lb/m/b/m;ZLb/f/a;Landroid/view/View;Lb/m/b/t0;Landroid/graphics/Rect;)V
    .locals 0

    iput-object p1, p0, Lb/m/b/p0;->b:Lb/m/b/m;

    iput-object p2, p0, Lb/m/b/p0;->c:Lb/m/b/m;

    iput-boolean p3, p0, Lb/m/b/p0;->d:Z

    iput-object p4, p0, Lb/m/b/p0;->e:Lb/f/a;

    iput-object p5, p0, Lb/m/b/p0;->f:Landroid/view/View;

    iput-object p6, p0, Lb/m/b/p0;->g:Lb/m/b/t0;

    iput-object p7, p0, Lb/m/b/p0;->h:Landroid/graphics/Rect;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    iget-object v0, p0, Lb/m/b/p0;->b:Lb/m/b/m;

    iget-object v1, p0, Lb/m/b/p0;->c:Lb/m/b/m;

    iget-boolean v2, p0, Lb/m/b/p0;->d:Z

    iget-object v3, p0, Lb/m/b/p0;->e:Lb/f/a;

    const/4 v4, 0x0

    invoke-static {v0, v1, v2, v3, v4}, Lb/m/b/r0;->c(Lb/m/b/m;Lb/m/b/m;ZLb/f/a;Z)V

    iget-object v0, p0, Lb/m/b/p0;->f:Landroid/view/View;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lb/m/b/p0;->g:Lb/m/b/t0;

    iget-object v2, p0, Lb/m/b/p0;->h:Landroid/graphics/Rect;

    invoke-virtual {v1, v0, v2}, Lb/m/b/t0;->j(Landroid/view/View;Landroid/graphics/Rect;)V

    :cond_0
    return-void
.end method
