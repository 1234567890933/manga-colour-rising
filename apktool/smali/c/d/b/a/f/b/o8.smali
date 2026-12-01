.class public final Lc/d/b/a/f/b/o8;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Landroid/content/ComponentName;

.field public final synthetic c:Lc/d/b/a/f/b/m8;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/m8;Landroid/content/ComponentName;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/o8;->c:Lc/d/b/a/f/b/m8;

    iput-object p2, p0, Lc/d/b/a/f/b/o8;->b:Landroid/content/ComponentName;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/f/b/o8;->c:Lc/d/b/a/f/b/m8;

    iget-object v0, v0, Lc/d/b/a/f/b/m8;->c:Lc/d/b/a/f/b/s7;

    iget-object v1, p0, Lc/d/b/a/f/b/o8;->b:Landroid/content/ComponentName;

    invoke-static {v0, v1}, Lc/d/b/a/f/b/s7;->x(Lc/d/b/a/f/b/s7;Landroid/content/ComponentName;)V

    return-void
.end method
