.class public Lb/b/c/j;
.super Lb/b/c/i;
.source ""

# interfaces
.implements Lb/b/h/i/g$a;
.implements Landroid/view/LayoutInflater$Factory2;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/b/c/j$e;,
        Lb/b/c/j$g;,
        Lb/b/c/j$f;,
        Lb/b/c/j$d;,
        Lb/b/c/j$h;,
        Lb/b/c/j$i;,
        Lb/b/c/j$b;,
        Lb/b/c/j$j;,
        Lb/b/c/j$c;
    }
.end annotation


# static fields
.field public static final a0:Lb/f/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/f/h<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final b0:[I

.field public static final c0:Z

.field public static final d0:Z


# instance fields
.field public A:Z

.field public B:Z

.field public C:Z

.field public D:Z

.field public E:Z

.field public F:Z

.field public G:[Lb/b/c/j$i;

.field public H:Lb/b/c/j$i;

.field public I:Z

.field public J:Z

.field public K:Z

.field public L:Z

.field public M:Z

.field public N:I

.field public O:I

.field public P:Z

.field public Q:Z

.field public R:Lb/b/c/j$f;

.field public S:Lb/b/c/j$f;

.field public T:Z

.field public U:I

.field public final V:Ljava/lang/Runnable;

.field public W:Z

.field public X:Landroid/graphics/Rect;

.field public Y:Landroid/graphics/Rect;

.field public Z:Lb/b/c/q;

.field public final e:Ljava/lang/Object;

.field public final f:Landroid/content/Context;

.field public g:Landroid/view/Window;

.field public h:Lb/b/c/j$d;

.field public final i:Lb/b/c/h;

.field public j:Lb/b/c/a;

.field public k:Landroid/view/MenuInflater;

.field public l:Ljava/lang/CharSequence;

.field public m:Lb/b/i/e0;

.field public n:Lb/b/c/j$b;

.field public o:Lb/b/c/j$j;

.field public p:Lb/b/h/a;

.field public q:Landroidx/appcompat/widget/ActionBarContextView;

.field public r:Landroid/widget/PopupWindow;

.field public s:Ljava/lang/Runnable;

.field public t:Lb/i/j/w;

.field public u:Z

.field public v:Landroid/view/ViewGroup;

.field public w:Landroid/widget/TextView;

.field public x:Landroid/view/View;

.field public y:Z

.field public z:Z


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    new-instance v0, Lb/f/h;

    invoke-direct {v0}, Lb/f/h;-><init>()V

    sput-object v0, Lb/b/c/j;->a0:Lb/f/h;

    const/4 v0, 0x1

    new-array v1, v0, [I

    const v2, 0x1010054

    const/4 v3, 0x0

    aput v2, v1, v3

    sput-object v1, Lb/b/c/j;->b0:[I

    sget-object v1, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    const-string v2, "robolectric"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    xor-int/2addr v1, v0

    sput-boolean v1, Lb/b/c/j;->c0:Z

    sput-boolean v0, Lb/b/c/j;->d0:Z

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/view/Window;Lb/b/c/h;Ljava/lang/Object;)V
    .locals 3

    invoke-direct {p0}, Lb/b/c/i;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lb/b/c/j;->t:Lb/i/j/w;

    const/16 v1, -0x64

    iput v1, p0, Lb/b/c/j;->N:I

    new-instance v2, Lb/b/c/j$a;

    invoke-direct {v2, p0}, Lb/b/c/j$a;-><init>(Lb/b/c/j;)V

    iput-object v2, p0, Lb/b/c/j;->V:Ljava/lang/Runnable;

    iput-object p1, p0, Lb/b/c/j;->f:Landroid/content/Context;

    iput-object p3, p0, Lb/b/c/j;->i:Lb/b/c/h;

    iput-object p4, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    instance-of p3, p4, Landroid/app/Dialog;

    if-eqz p3, :cond_2

    :goto_0
    if-eqz p1, :cond_1

    .line 1
    instance-of p3, p1, Lb/b/c/g;

    if-eqz p3, :cond_0

    check-cast p1, Lb/b/c/g;

    goto :goto_1

    :cond_0
    instance-of p3, p1, Landroid/content/ContextWrapper;

    if-eqz p3, :cond_1

    check-cast p1, Landroid/content/ContextWrapper;

    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object p1

    goto :goto_0

    :cond_1
    move-object p1, v0

    :goto_1
    if-eqz p1, :cond_2

    .line 2
    invoke-virtual {p1}, Lb/b/c/g;->t()Lb/b/c/i;

    move-result-object p1

    invoke-virtual {p1}, Lb/b/c/i;->g()I

    move-result p1

    iput p1, p0, Lb/b/c/j;->N:I

    :cond_2
    iget p1, p0, Lb/b/c/j;->N:I

    if-ne p1, v1, :cond_3

    sget-object p1, Lb/b/c/j;->a0:Lb/f/h;

    iget-object p3, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p3

    .line 3
    invoke-virtual {p1, p3, v0}, Lb/f/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    .line 4
    check-cast p3, Ljava/lang/Integer;

    if-eqz p3, :cond_3

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    iput p3, p0, Lb/b/c/j;->N:I

    iget-object p3, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3}, Lb/f/h;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    if-eqz p2, :cond_4

    invoke-virtual {p0, p2}, Lb/b/c/j;->C(Landroid/view/Window;)V

    :cond_4
    invoke-static {}, Lb/b/i/j;->e()V

    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/CharSequence;)V
    .locals 1

    iput-object p1, p0, Lb/b/c/j;->l:Ljava/lang/CharSequence;

    iget-object v0, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lb/b/i/e0;->setWindowTitle(Ljava/lang/CharSequence;)V

    goto :goto_0

    .line 1
    :cond_0
    iget-object v0, p0, Lb/b/c/j;->j:Lb/b/c/a;

    if-eqz v0, :cond_1

    .line 2
    check-cast v0, Lb/b/c/t;

    .line 3
    iget-object v0, v0, Lb/b/c/t;->e:Lb/b/i/f0;

    invoke-interface {v0, p1}, Lb/b/i/f0;->setWindowTitle(Ljava/lang/CharSequence;)V

    goto :goto_0

    .line 4
    :cond_1
    iget-object v0, p0, Lb/b/c/j;->w:Landroid/widget/TextView;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public final B(Z)Z
    .locals 12

    iget-boolean v0, p0, Lb/b/c/j;->M:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    .line 1
    :cond_0
    iget v0, p0, Lb/b/c/j;->N:I

    const/16 v2, -0x64

    if-eq v0, v2, :cond_1

    goto :goto_0

    .line 2
    :cond_1
    sget v0, Lb/b/c/i;->b:I

    .line 3
    :goto_0
    iget-object v2, p0, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-virtual {p0, v2, v0}, Lb/b/c/j;->S(Landroid/content/Context;I)I

    move-result v2

    .line 4
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    iget-object v4, p0, Lb/b/c/j;->f:Landroid/content/Context;

    const/4 v5, 0x0

    invoke-virtual {p0, v4, v2, v5}, Lb/b/c/j;->G(Landroid/content/Context;ILandroid/content/res/Configuration;)Landroid/content/res/Configuration;

    move-result-object v2

    .line 5
    iget-boolean v4, p0, Lb/b/c/j;->Q:Z

    const/16 v6, 0x18

    const/4 v7, 0x1

    if-nez v4, :cond_6

    iget-object v4, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    instance-of v4, v4, Landroid/app/Activity;

    if-eqz v4, :cond_6

    iget-object v4, p0, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v4

    if-nez v4, :cond_2

    move v4, v1

    goto :goto_4

    :cond_2
    const/16 v8, 0x1d

    if-lt v3, v8, :cond_3

    const/high16 v8, 0x100c0000

    goto :goto_1

    :cond_3
    if-lt v3, v6, :cond_4

    const/high16 v8, 0xc0000

    goto :goto_1

    :cond_4
    move v8, v1

    :goto_1
    :try_start_0
    new-instance v9, Landroid/content/ComponentName;

    iget-object v10, p0, Lb/b/c/j;->f:Landroid/content/Context;

    iget-object v11, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v11

    invoke-direct {v9, v10, v11}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v4, v9, v8}, Landroid/content/pm/PackageManager;->getActivityInfo(Landroid/content/ComponentName;I)Landroid/content/pm/ActivityInfo;

    move-result-object v4

    if-eqz v4, :cond_5

    iget v4, v4, Landroid/content/pm/ActivityInfo;->configChanges:I

    and-int/lit16 v4, v4, 0x200

    if-eqz v4, :cond_5

    move v4, v7

    goto :goto_2

    :cond_5
    move v4, v1

    :goto_2
    iput-boolean v4, p0, Lb/b/c/j;->P:Z
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception v4

    const-string v8, "AppCompatDelegate"

    const-string v9, "Exception while getting ActivityInfo"

    invoke-static {v8, v9, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iput-boolean v1, p0, Lb/b/c/j;->P:Z

    :cond_6
    :goto_3
    iput-boolean v7, p0, Lb/b/c/j;->Q:Z

    iget-boolean v4, p0, Lb/b/c/j;->P:Z

    .line 6
    :goto_4
    iget-object v8, p0, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    invoke-virtual {v8}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v8

    iget v8, v8, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v8, v8, 0x30

    iget v2, v2, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v2, v2, 0x30

    const/16 v9, 0x1c

    if-eq v8, v2, :cond_b

    if-eqz p1, :cond_b

    if-nez v4, :cond_b

    iget-boolean p1, p0, Lb/b/c/j;->J:Z

    if-eqz p1, :cond_b

    sget-boolean p1, Lb/b/c/j;->c0:Z

    if-nez p1, :cond_7

    iget-boolean p1, p0, Lb/b/c/j;->K:Z

    if-eqz p1, :cond_b

    :cond_7
    iget-object p1, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    instance-of v10, p1, Landroid/app/Activity;

    if-eqz v10, :cond_b

    check-cast p1, Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->isChild()Z

    move-result p1

    if-nez p1, :cond_b

    iget-object p1, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    check-cast p1, Landroid/app/Activity;

    .line 7
    sget v10, Lb/i/b/b;->b:I

    if-lt v3, v9, :cond_8

    goto :goto_5

    :cond_8
    const/16 v10, 0x17

    if-gt v3, v10, :cond_9

    new-instance v10, Landroid/os/Handler;

    invoke-virtual {p1}, Landroid/app/Activity;->getMainLooper()Landroid/os/Looper;

    move-result-object v11

    invoke-direct {v10, v11}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v11, Lb/i/b/a;

    invoke-direct {v11, p1}, Lb/i/b/a;-><init>(Landroid/app/Activity;)V

    invoke-virtual {v10, v11}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_6

    :cond_9
    invoke-static {p1}, Lb/i/b/c;->b(Landroid/app/Activity;)Z

    move-result v10

    if-nez v10, :cond_a

    :goto_5
    invoke-virtual {p1}, Landroid/app/Activity;->recreate()V

    :cond_a
    :goto_6
    move p1, v7

    goto :goto_7

    :cond_b
    move p1, v1

    :goto_7
    if-nez p1, :cond_1a

    if-eq v8, v2, :cond_1a

    .line 8
    iget-object p1, p0, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    new-instance v8, Landroid/content/res/Configuration;

    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v10

    invoke-direct {v8, v10}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v10

    iget v10, v10, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v10, v10, -0x31

    or-int/2addr v2, v10

    iput v2, v8, Landroid/content/res/Configuration;->uiMode:I

    invoke-virtual {p1, v8, v5}, Landroid/content/res/Resources;->updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V

    const/16 v2, 0x1a

    if-ge v3, v2, :cond_16

    if-lt v3, v9, :cond_c

    goto/16 :goto_e

    :cond_c
    const-string v2, "mDrawableCache"

    const-string v9, "ResourcesFlusher"

    if-lt v3, v6, :cond_12

    .line 9
    sget-boolean v3, Lb/b/a;->h:Z

    if-nez v3, :cond_d

    :try_start_1
    const-class v3, Landroid/content/res/Resources;

    const-string v6, "mResourcesImpl"

    invoke-virtual {v3, v6}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    sput-object v3, Lb/b/a;->g:Ljava/lang/reflect/Field;

    invoke-virtual {v3, v7}, Ljava/lang/reflect/Field;->setAccessible(Z)V
    :try_end_1
    .catch Ljava/lang/NoSuchFieldException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_8

    :catch_1
    move-exception v3

    const-string v6, "Could not retrieve Resources#mResourcesImpl field"

    invoke-static {v9, v6, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_8
    sput-boolean v7, Lb/b/a;->h:Z

    :cond_d
    sget-object v3, Lb/b/a;->g:Ljava/lang/reflect/Field;

    if-nez v3, :cond_e

    goto/16 :goto_e

    :cond_e
    :try_start_2
    invoke-virtual {v3, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_9

    :catch_2
    move-exception p1

    const-string v3, "Could not retrieve value from Resources#mResourcesImpl"

    invoke-static {v9, v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    move-object p1, v5

    :goto_9
    if-nez p1, :cond_f

    goto :goto_e

    :cond_f
    sget-boolean v3, Lb/b/a;->b:Z

    if-nez v3, :cond_10

    :try_start_3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    sput-object v2, Lb/b/a;->a:Ljava/lang/reflect/Field;

    invoke-virtual {v2, v7}, Ljava/lang/reflect/Field;->setAccessible(Z)V
    :try_end_3
    .catch Ljava/lang/NoSuchFieldException; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_a

    :catch_3
    move-exception v2

    const-string v3, "Could not retrieve ResourcesImpl#mDrawableCache field"

    invoke-static {v9, v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_a
    sput-boolean v7, Lb/b/a;->b:Z

    :cond_10
    sget-object v2, Lb/b/a;->a:Ljava/lang/reflect/Field;

    if-eqz v2, :cond_11

    :try_start_4
    invoke-virtual {v2, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5
    :try_end_4
    .catch Ljava/lang/IllegalAccessException; {:try_start_4 .. :try_end_4} :catch_4

    goto :goto_b

    :catch_4
    move-exception p1

    const-string v2, "Could not retrieve value from ResourcesImpl#mDrawableCache"

    invoke-static {v9, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_11
    :goto_b
    if-eqz v5, :cond_16

    invoke-static {v5}, Lb/b/a;->a(Ljava/lang/Object;)V

    goto :goto_e

    .line 10
    :cond_12
    sget-boolean v3, Lb/b/a;->b:Z

    if-nez v3, :cond_13

    :try_start_5
    const-class v3, Landroid/content/res/Resources;

    invoke-virtual {v3, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    sput-object v2, Lb/b/a;->a:Ljava/lang/reflect/Field;

    invoke-virtual {v2, v7}, Ljava/lang/reflect/Field;->setAccessible(Z)V
    :try_end_5
    .catch Ljava/lang/NoSuchFieldException; {:try_start_5 .. :try_end_5} :catch_5

    goto :goto_c

    :catch_5
    move-exception v2

    const-string v3, "Could not retrieve Resources#mDrawableCache field"

    invoke-static {v9, v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_c
    sput-boolean v7, Lb/b/a;->b:Z

    :cond_13
    sget-object v2, Lb/b/a;->a:Ljava/lang/reflect/Field;

    if-eqz v2, :cond_14

    :try_start_6
    invoke-virtual {v2, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5
    :try_end_6
    .catch Ljava/lang/IllegalAccessException; {:try_start_6 .. :try_end_6} :catch_6

    goto :goto_d

    :catch_6
    move-exception p1

    const-string v2, "Could not retrieve value from Resources#mDrawableCache"

    invoke-static {v9, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_14
    :goto_d
    if-nez v5, :cond_15

    goto :goto_e

    :cond_15
    invoke-static {v5}, Lb/b/a;->a(Ljava/lang/Object;)V

    .line 11
    :cond_16
    :goto_e
    iget p1, p0, Lb/b/c/j;->O:I

    if-eqz p1, :cond_17

    iget-object v2, p0, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-virtual {v2, p1}, Landroid/content/Context;->setTheme(I)V

    iget-object p1, p0, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p1

    iget v2, p0, Lb/b/c/j;->O:I

    invoke-virtual {p1, v2, v7}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    :cond_17
    if-eqz v4, :cond_1b

    iget-object p1, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    instance-of v2, p1, Landroid/app/Activity;

    if-eqz v2, :cond_1b

    check-cast p1, Landroid/app/Activity;

    instance-of v2, p1, Lb/p/g;

    if-eqz v2, :cond_19

    move-object v2, p1

    check-cast v2, Lb/p/g;

    invoke-interface {v2}, Lb/p/g;->a()Lb/p/d;

    move-result-object v2

    check-cast v2, Lb/p/h;

    .line 12
    iget-object v2, v2, Lb/p/h;->b:Lb/p/d$b;

    .line 13
    sget-object v3, Lb/p/d$b;->e:Lb/p/d$b;

    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v2

    if-ltz v2, :cond_18

    move v1, v7

    :cond_18
    if-eqz v1, :cond_1b

    goto :goto_f

    .line 15
    :cond_19
    iget-boolean v1, p0, Lb/b/c/j;->L:Z

    if-eqz v1, :cond_1b

    :goto_f
    invoke-virtual {p1, v8}, Landroid/app/Activity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    goto :goto_10

    :cond_1a
    move v7, p1

    :cond_1b
    :goto_10
    if-eqz v7, :cond_1c

    .line 16
    iget-object p1, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    instance-of v1, p1, Lb/b/c/g;

    if-eqz v1, :cond_1c

    check-cast p1, Lb/b/c/g;

    invoke-virtual {p1}, Lb/b/c/g;->w()V

    :cond_1c
    if-nez v0, :cond_1d

    .line 17
    iget-object p1, p0, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-virtual {p0, p1}, Lb/b/c/j;->N(Landroid/content/Context;)Lb/b/c/j$f;

    move-result-object p1

    invoke-virtual {p1}, Lb/b/c/j$f;->e()V

    goto :goto_11

    :cond_1d
    iget-object p1, p0, Lb/b/c/j;->R:Lb/b/c/j$f;

    if-eqz p1, :cond_1e

    invoke-virtual {p1}, Lb/b/c/j$f;->a()V

    :cond_1e
    :goto_11
    const/4 p1, 0x3

    if-ne v0, p1, :cond_20

    iget-object p1, p0, Lb/b/c/j;->f:Landroid/content/Context;

    .line 18
    iget-object v0, p0, Lb/b/c/j;->S:Lb/b/c/j$f;

    if-nez v0, :cond_1f

    new-instance v0, Lb/b/c/j$e;

    invoke-direct {v0, p0, p1}, Lb/b/c/j$e;-><init>(Lb/b/c/j;Landroid/content/Context;)V

    iput-object v0, p0, Lb/b/c/j;->S:Lb/b/c/j$f;

    :cond_1f
    iget-object p1, p0, Lb/b/c/j;->S:Lb/b/c/j$f;

    .line 19
    invoke-virtual {p1}, Lb/b/c/j$f;->e()V

    goto :goto_12

    :cond_20
    iget-object p1, p0, Lb/b/c/j;->S:Lb/b/c/j$f;

    if-eqz p1, :cond_21

    invoke-virtual {p1}, Lb/b/c/j$f;->a()V

    :cond_21
    :goto_12
    return v7
.end method

.method public final C(Landroid/view/Window;)V
    .locals 3

    iget-object v0, p0, Lb/b/c/j;->g:Landroid/view/Window;

    const-string v1, "AppCompat has already installed itself into the Window"

    if-nez v0, :cond_2

    invoke-virtual {p1}, Landroid/view/Window;->getCallback()Landroid/view/Window$Callback;

    move-result-object v0

    instance-of v2, v0, Lb/b/c/j$d;

    if-nez v2, :cond_1

    new-instance v1, Lb/b/c/j$d;

    invoke-direct {v1, p0, v0}, Lb/b/c/j$d;-><init>(Lb/b/c/j;Landroid/view/Window$Callback;)V

    iput-object v1, p0, Lb/b/c/j;->h:Lb/b/c/j$d;

    invoke-virtual {p1, v1}, Landroid/view/Window;->setCallback(Landroid/view/Window$Callback;)V

    iget-object v0, p0, Lb/b/c/j;->f:Landroid/content/Context;

    const/4 v1, 0x0

    sget-object v2, Lb/b/c/j;->b0:[I

    invoke-static {v0, v1, v2}, Lb/b/i/a1;->q(Landroid/content/Context;Landroid/util/AttributeSet;[I)Lb/b/i/a1;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lb/b/i/a1;->h(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {p1, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 1
    :cond_0
    iget-object v0, v0, Lb/b/i/a1;->b:Landroid/content/res/TypedArray;

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 2
    iput-object p1, p0, Lb/b/c/j;->g:Landroid/view/Window;

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public D(ILb/b/c/j$i;Landroid/view/Menu;)V
    .locals 0

    if-nez p3, :cond_0

    if-eqz p2, :cond_0

    iget-object p3, p2, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    :cond_0
    if-eqz p2, :cond_1

    iget-boolean p2, p2, Lb/b/c/j$i;->m:Z

    if-nez p2, :cond_1

    return-void

    :cond_1
    iget-boolean p2, p0, Lb/b/c/j;->M:Z

    if-nez p2, :cond_2

    iget-object p2, p0, Lb/b/c/j;->h:Lb/b/c/j$d;

    .line 1
    iget-object p2, p2, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    .line 2
    invoke-interface {p2, p1, p3}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    :cond_2
    return-void
.end method

.method public E(Lb/b/h/i/g;)V
    .locals 2

    iget-boolean v0, p0, Lb/b/c/j;->F:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lb/b/c/j;->F:Z

    iget-object v0, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    invoke-interface {v0}, Lb/b/i/e0;->l()V

    invoke-virtual {p0}, Lb/b/c/j;->P()Landroid/view/Window$Callback;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-boolean v1, p0, Lb/b/c/j;->M:Z

    if-nez v1, :cond_1

    const/16 v1, 0x6c

    invoke-interface {v0, v1, p1}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    :cond_1
    const/4 p1, 0x0

    iput-boolean p1, p0, Lb/b/c/j;->F:Z

    return-void
.end method

.method public F(Lb/b/c/j$i;Z)V
    .locals 3

    if-eqz p2, :cond_0

    iget v0, p1, Lb/b/c/j$i;->a:I

    if-nez v0, :cond_0

    iget-object v0, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lb/b/i/e0;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p1, p1, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    invoke-virtual {p0, p1}, Lb/b/c/j;->E(Lb/b/h/i/g;)V

    return-void

    :cond_0
    iget-object v0, p0, Lb/b/c/j;->f:Landroid/content/Context;

    const-string v1, "window"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-boolean v2, p1, Lb/b/c/j$i;->m:Z

    if-eqz v2, :cond_1

    iget-object v2, p1, Lb/b/c/j$i;->e:Landroid/view/ViewGroup;

    if-eqz v2, :cond_1

    invoke-interface {v0, v2}, Landroid/view/WindowManager;->removeView(Landroid/view/View;)V

    if-eqz p2, :cond_1

    iget p2, p1, Lb/b/c/j$i;->a:I

    invoke-virtual {p0, p2, p1, v1}, Lb/b/c/j;->D(ILb/b/c/j$i;Landroid/view/Menu;)V

    :cond_1
    const/4 p2, 0x0

    iput-boolean p2, p1, Lb/b/c/j$i;->k:Z

    iput-boolean p2, p1, Lb/b/c/j$i;->l:Z

    iput-boolean p2, p1, Lb/b/c/j$i;->m:Z

    iput-object v1, p1, Lb/b/c/j$i;->f:Landroid/view/View;

    const/4 p2, 0x1

    iput-boolean p2, p1, Lb/b/c/j$i;->o:Z

    iget-object p2, p0, Lb/b/c/j;->H:Lb/b/c/j$i;

    if-ne p2, p1, :cond_2

    iput-object v1, p0, Lb/b/c/j;->H:Lb/b/c/j$i;

    :cond_2
    return-void
.end method

.method public final G(Landroid/content/Context;ILandroid/content/res/Configuration;)Landroid/content/res/Configuration;
    .locals 1

    const/4 v0, 0x1

    if-eq p2, v0, :cond_1

    const/4 v0, 0x2

    if-eq p2, v0, :cond_0

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p1

    iget p1, p1, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 p1, p1, 0x30

    goto :goto_0

    :cond_0
    const/16 p1, 0x20

    goto :goto_0

    :cond_1
    const/16 p1, 0x10

    :goto_0
    new-instance p2, Landroid/content/res/Configuration;

    invoke-direct {p2}, Landroid/content/res/Configuration;-><init>()V

    const/4 v0, 0x0

    iput v0, p2, Landroid/content/res/Configuration;->fontScale:F

    if-eqz p3, :cond_2

    invoke-virtual {p2, p3}, Landroid/content/res/Configuration;->setTo(Landroid/content/res/Configuration;)V

    :cond_2
    iget p3, p2, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 p3, p3, -0x31

    or-int/2addr p1, p3

    iput p1, p2, Landroid/content/res/Configuration;->uiMode:I

    return-object p2
.end method

.method public H(Landroid/view/KeyEvent;)Z
    .locals 6

    iget-object v0, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    instance-of v1, v0, Lb/i/j/e$a;

    const/4 v2, 0x1

    if-nez v1, :cond_0

    instance-of v0, v0, Lb/b/c/o;

    if-eqz v0, :cond_1

    :cond_0
    iget-object v0, p0, Lb/b/c/j;->g:Landroid/view/Window;

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {v0, p1}, Lb/i/j/e;->a(Landroid/view/View;Landroid/view/KeyEvent;)Z

    move-result v0

    if-eqz v0, :cond_1

    return v2

    :cond_1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    const/16 v1, 0x52

    if-ne v0, v1, :cond_2

    iget-object v0, p0, Lb/b/c/j;->h:Lb/b/c/j$d;

    .line 1
    iget-object v0, v0, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    .line 2
    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result v0

    if-eqz v0, :cond_2

    return v2

    :cond_2
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    move-result v3

    const/4 v4, 0x0

    if-nez v3, :cond_3

    move v3, v2

    goto :goto_0

    :cond_3
    move v3, v4

    :goto_0
    const/4 v5, 0x4

    if-eqz v3, :cond_8

    if-eq v0, v5, :cond_5

    if-eq v0, v1, :cond_4

    goto :goto_2

    .line 3
    :cond_4
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getRepeatCount()I

    move-result v0

    if-nez v0, :cond_17

    invoke-virtual {p0, v4}, Lb/b/c/j;->O(I)Lb/b/c/j$i;

    move-result-object v0

    iget-boolean v1, v0, Lb/b/c/j$i;->m:Z

    if-nez v1, :cond_17

    invoke-virtual {p0, v0, p1}, Lb/b/c/j;->V(Lb/b/c/j$i;Landroid/view/KeyEvent;)Z

    goto/16 :goto_9

    .line 4
    :cond_5
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getFlags()I

    move-result p1

    and-int/lit16 p1, p1, 0x80

    if-eqz p1, :cond_6

    goto :goto_1

    :cond_6
    move v2, v4

    :goto_1
    iput-boolean v2, p0, Lb/b/c/j;->I:Z

    :cond_7
    :goto_2
    move v2, v4

    goto/16 :goto_9

    :cond_8
    if-eq v0, v5, :cond_12

    if-eq v0, v1, :cond_9

    goto :goto_2

    .line 5
    :cond_9
    iget-object v0, p0, Lb/b/c/j;->p:Lb/b/h/a;

    if-eqz v0, :cond_a

    goto/16 :goto_9

    :cond_a
    invoke-virtual {p0, v4}, Lb/b/c/j;->O(I)Lb/b/c/j$i;

    move-result-object v0

    iget-object v1, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    if-eqz v1, :cond_c

    invoke-interface {v1}, Lb/b/i/e0;->g()Z

    move-result v1

    if-eqz v1, :cond_c

    iget-object v1, p0, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-static {v1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/ViewConfiguration;->hasPermanentMenuKey()Z

    move-result v1

    if-nez v1, :cond_c

    iget-object v1, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    invoke-interface {v1}, Lb/b/i/e0;->b()Z

    move-result v1

    if-nez v1, :cond_b

    iget-boolean v1, p0, Lb/b/c/j;->M:Z

    if-nez v1, :cond_f

    invoke-virtual {p0, v0, p1}, Lb/b/c/j;->V(Lb/b/c/j$i;Landroid/view/KeyEvent;)Z

    move-result p1

    if-eqz p1, :cond_f

    iget-object p1, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    invoke-interface {p1}, Lb/b/i/e0;->f()Z

    move-result p1

    goto :goto_5

    :cond_b
    iget-object p1, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    invoke-interface {p1}, Lb/b/i/e0;->e()Z

    move-result p1

    goto :goto_5

    :cond_c
    iget-boolean v1, v0, Lb/b/c/j$i;->m:Z

    if-nez v1, :cond_10

    iget-boolean v3, v0, Lb/b/c/j$i;->l:Z

    if-eqz v3, :cond_d

    goto :goto_4

    :cond_d
    iget-boolean v1, v0, Lb/b/c/j$i;->k:Z

    if-eqz v1, :cond_f

    iget-boolean v1, v0, Lb/b/c/j$i;->p:Z

    if-eqz v1, :cond_e

    iput-boolean v4, v0, Lb/b/c/j$i;->k:Z

    invoke-virtual {p0, v0, p1}, Lb/b/c/j;->V(Lb/b/c/j$i;Landroid/view/KeyEvent;)Z

    move-result v1

    goto :goto_3

    :cond_e
    move v1, v2

    :goto_3
    if-eqz v1, :cond_f

    invoke-virtual {p0, v0, p1}, Lb/b/c/j;->T(Lb/b/c/j$i;Landroid/view/KeyEvent;)V

    move p1, v2

    goto :goto_5

    :cond_f
    move p1, v4

    goto :goto_5

    :cond_10
    :goto_4
    invoke-virtual {p0, v0, v2}, Lb/b/c/j;->F(Lb/b/c/j$i;Z)V

    move p1, v1

    :goto_5
    if-eqz p1, :cond_17

    iget-object p1, p0, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    const-string v0, "audio"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/media/AudioManager;

    if-eqz p1, :cond_11

    invoke-virtual {p1, v4}, Landroid/media/AudioManager;->playSoundEffect(I)V

    goto :goto_9

    :cond_11
    const-string p1, "AppCompatDelegate"

    const-string v0, "Couldn\'t get audio manager"

    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_9

    .line 6
    :cond_12
    iget-boolean p1, p0, Lb/b/c/j;->I:Z

    iput-boolean v4, p0, Lb/b/c/j;->I:Z

    invoke-virtual {p0, v4}, Lb/b/c/j;->O(I)Lb/b/c/j$i;

    move-result-object v0

    iget-boolean v1, v0, Lb/b/c/j$i;->m:Z

    if-eqz v1, :cond_13

    if-nez p1, :cond_17

    invoke-virtual {p0, v0, v2}, Lb/b/c/j;->F(Lb/b/c/j$i;Z)V

    goto :goto_9

    .line 7
    :cond_13
    iget-object p1, p0, Lb/b/c/j;->p:Lb/b/h/a;

    if-eqz p1, :cond_14

    invoke-virtual {p1}, Lb/b/h/a;->c()V

    goto :goto_7

    .line 8
    :cond_14
    invoke-virtual {p0}, Lb/b/c/j;->Q()V

    iget-object p1, p0, Lb/b/c/j;->j:Lb/b/c/a;

    if-eqz p1, :cond_16

    .line 9
    check-cast p1, Lb/b/c/t;

    .line 10
    iget-object v0, p1, Lb/b/c/t;->e:Lb/b/i/f0;

    if-eqz v0, :cond_15

    invoke-interface {v0}, Lb/b/i/f0;->m()Z

    move-result v0

    if-eqz v0, :cond_15

    iget-object p1, p1, Lb/b/c/t;->e:Lb/b/i/f0;

    invoke-interface {p1}, Lb/b/i/f0;->collapseActionView()V

    move p1, v2

    goto :goto_6

    :cond_15
    move p1, v4

    :goto_6
    if-eqz p1, :cond_16

    :goto_7
    move p1, v2

    goto :goto_8

    :cond_16
    move p1, v4

    :goto_8
    if-eqz p1, :cond_7

    :cond_17
    :goto_9
    return v2
.end method

.method public I(I)V
    .locals 3

    invoke-virtual {p0, p1}, Lb/b/c/j;->O(I)Lb/b/c/j$i;

    move-result-object v0

    iget-object v1, v0, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    if-eqz v1, :cond_1

    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    iget-object v2, v0, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    invoke-virtual {v2, v1}, Lb/b/h/i/g;->w(Landroid/os/Bundle;)V

    invoke-virtual {v1}, Landroid/os/Bundle;->size()I

    move-result v2

    if-lez v2, :cond_0

    iput-object v1, v0, Lb/b/c/j$i;->q:Landroid/os/Bundle;

    :cond_0
    iget-object v1, v0, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    invoke-virtual {v1}, Lb/b/h/i/g;->A()V

    iget-object v1, v0, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    invoke-virtual {v1}, Lb/b/h/i/g;->clear()V

    :cond_1
    const/4 v1, 0x1

    iput-boolean v1, v0, Lb/b/c/j$i;->p:Z

    iput-boolean v1, v0, Lb/b/c/j$i;->o:Z

    const/16 v0, 0x6c

    if-eq p1, v0, :cond_2

    if-nez p1, :cond_3

    :cond_2
    iget-object p1, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    if-eqz p1, :cond_3

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lb/b/c/j;->O(I)Lb/b/c/j$i;

    move-result-object v0

    iput-boolean p1, v0, Lb/b/c/j$i;->k:Z

    const/4 p1, 0x0

    invoke-virtual {p0, v0, p1}, Lb/b/c/j;->V(Lb/b/c/j$i;Landroid/view/KeyEvent;)Z

    :cond_3
    return-void
.end method

.method public J()V
    .locals 1

    iget-object v0, p0, Lb/b/c/j;->t:Lb/i/j/w;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lb/i/j/w;->b()V

    :cond_0
    return-void
.end method

.method public final K()V
    .locals 10

    sget-object v0, Lb/b/b;->j:[I

    iget-boolean v1, p0, Lb/b/c/j;->u:Z

    if-nez v1, :cond_1b

    .line 1
    iget-object v1, p0, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-virtual {v1, v0}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v1

    const/16 v2, 0x75

    invoke-virtual {v1, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_1a

    const/16 v3, 0x7e

    const/4 v4, 0x0

    invoke-virtual {v1, v3, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    const/16 v5, 0x6c

    const/4 v6, 0x1

    if-eqz v3, :cond_0

    invoke-virtual {p0, v6}, Lb/b/c/j;->u(I)Z

    goto :goto_0

    :cond_0
    invoke-virtual {v1, v2, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {p0, v5}, Lb/b/c/j;->u(I)Z

    :cond_1
    :goto_0
    const/16 v2, 0x76

    invoke-virtual {v1, v2, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    const/16 v3, 0x6d

    if-eqz v2, :cond_2

    invoke-virtual {p0, v3}, Lb/b/c/j;->u(I)Z

    :cond_2
    const/16 v2, 0x77

    invoke-virtual {v1, v2, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    if-eqz v2, :cond_3

    const/16 v2, 0xa

    invoke-virtual {p0, v2}, Lb/b/c/j;->u(I)Z

    :cond_3
    invoke-virtual {v1, v4, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    iput-boolean v2, p0, Lb/b/c/j;->D:Z

    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {p0}, Lb/b/c/j;->L()V

    iget-object v1, p0, Lb/b/c/j;->g:Landroid/view/Window;

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    iget-object v1, p0, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    iget-boolean v2, p0, Lb/b/c/j;->E:Z

    const/4 v7, 0x0

    if-nez v2, :cond_9

    iget-boolean v2, p0, Lb/b/c/j;->D:Z

    if-eqz v2, :cond_4

    const v2, 0x7f0d000c

    invoke-virtual {v1, v2, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    iput-boolean v4, p0, Lb/b/c/j;->B:Z

    iput-boolean v4, p0, Lb/b/c/j;->A:Z

    goto/16 :goto_3

    :cond_4
    iget-boolean v1, p0, Lb/b/c/j;->A:Z

    if-eqz v1, :cond_8

    new-instance v1, Landroid/util/TypedValue;

    invoke-direct {v1}, Landroid/util/TypedValue;-><init>()V

    iget-object v2, p0, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v2

    const v8, 0x7f040009

    invoke-virtual {v2, v8, v1, v6}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v2, v1, Landroid/util/TypedValue;->resourceId:I

    if-eqz v2, :cond_5

    new-instance v2, Lb/b/h/c;

    iget-object v8, p0, Lb/b/c/j;->f:Landroid/content/Context;

    iget v1, v1, Landroid/util/TypedValue;->resourceId:I

    invoke-direct {v2, v8, v1}, Lb/b/h/c;-><init>(Landroid/content/Context;I)V

    goto :goto_1

    :cond_5
    iget-object v2, p0, Lb/b/c/j;->f:Landroid/content/Context;

    :goto_1
    invoke-static {v2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    const v2, 0x7f0d0017

    invoke-virtual {v1, v2, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    const v2, 0x7f0a00b9

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Lb/b/i/e0;

    iput-object v2, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    invoke-virtual {p0}, Lb/b/c/j;->P()Landroid/view/Window$Callback;

    move-result-object v8

    invoke-interface {v2, v8}, Lb/b/i/e0;->setWindowCallback(Landroid/view/Window$Callback;)V

    iget-boolean v2, p0, Lb/b/c/j;->B:Z

    if-eqz v2, :cond_6

    iget-object v2, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    invoke-interface {v2, v3}, Lb/b/i/e0;->k(I)V

    :cond_6
    iget-boolean v2, p0, Lb/b/c/j;->y:Z

    if-eqz v2, :cond_7

    iget-object v2, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    const/4 v3, 0x2

    invoke-interface {v2, v3}, Lb/b/i/e0;->k(I)V

    :cond_7
    iget-boolean v2, p0, Lb/b/c/j;->z:Z

    if-eqz v2, :cond_b

    iget-object v2, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    const/4 v3, 0x5

    invoke-interface {v2, v3}, Lb/b/i/e0;->k(I)V

    goto :goto_3

    :cond_8
    move-object v1, v7

    goto :goto_3

    :cond_9
    iget-boolean v2, p0, Lb/b/c/j;->C:Z

    if-eqz v2, :cond_a

    const v2, 0x7f0d0016

    goto :goto_2

    :cond_a
    const v2, 0x7f0d0015

    :goto_2
    invoke-virtual {v1, v2, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    :cond_b
    :goto_3
    if-eqz v1, :cond_19

    new-instance v2, Lb/b/c/k;

    invoke-direct {v2, p0}, Lb/b/c/k;-><init>(Lb/b/c/j;)V

    invoke-static {v1, v2}, Lb/i/j/p;->q(Landroid/view/View;Lb/i/j/k;)V

    iget-object v2, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    if-nez v2, :cond_c

    const v2, 0x7f0a0218

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    iput-object v2, p0, Lb/b/c/j;->w:Landroid/widget/TextView;

    .line 2
    :cond_c
    sget-object v2, Lb/b/i/g1;->a:Ljava/lang/reflect/Method;

    const-string v2, "ViewUtils"

    :try_start_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    const-string v8, "makeOptionalFitsSystemWindows"

    new-array v9, v4, [Ljava/lang/Class;

    invoke-virtual {v3, v8, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/reflect/Method;->isAccessible()Z

    move-result v8

    if-nez v8, :cond_d

    invoke-virtual {v3, v6}, Ljava/lang/reflect/Method;->setAccessible(Z)V

    :cond_d
    new-array v8, v4, [Ljava/lang/Object;

    invoke-virtual {v3, v1, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    :catch_0
    move-exception v3

    goto :goto_4

    :catch_1
    move-exception v3

    :goto_4
    const-string v8, "Could not invoke makeOptionalFitsSystemWindows"

    invoke-static {v2, v8, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_5

    :catch_2
    const-string v3, "Could not find method makeOptionalFitsSystemWindows. Oh well..."

    invoke-static {v2, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :goto_5
    const v2, 0x7f0a0034

    .line 3
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroidx/appcompat/widget/ContentFrameLayout;

    iget-object v3, p0, Lb/b/c/j;->g:Landroid/view/Window;

    const v8, 0x1020002

    invoke-virtual {v3, v8}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/view/ViewGroup;

    if-eqz v3, :cond_f

    :goto_6
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v9

    if-lez v9, :cond_e

    invoke-virtual {v3, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v9

    invoke-virtual {v3, v4}, Landroid/view/ViewGroup;->removeViewAt(I)V

    invoke-virtual {v2, v9}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    goto :goto_6

    :cond_e
    const/4 v9, -0x1

    invoke-virtual {v3, v9}, Landroid/view/ViewGroup;->setId(I)V

    invoke-virtual {v2, v8}, Landroid/widget/FrameLayout;->setId(I)V

    instance-of v9, v3, Landroid/widget/FrameLayout;

    if-eqz v9, :cond_f

    check-cast v3, Landroid/widget/FrameLayout;

    invoke-virtual {v3, v7}, Landroid/widget/FrameLayout;->setForeground(Landroid/graphics/drawable/Drawable;)V

    :cond_f
    iget-object v3, p0, Lb/b/c/j;->g:Landroid/view/Window;

    invoke-virtual {v3, v1}, Landroid/view/Window;->setContentView(Landroid/view/View;)V

    new-instance v3, Lb/b/c/l;

    invoke-direct {v3, p0}, Lb/b/c/l;-><init>(Lb/b/c/j;)V

    invoke-virtual {v2, v3}, Landroidx/appcompat/widget/ContentFrameLayout;->setAttachListener(Landroidx/appcompat/widget/ContentFrameLayout$a;)V

    .line 4
    iput-object v1, p0, Lb/b/c/j;->v:Landroid/view/ViewGroup;

    .line 5
    iget-object v1, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    instance-of v2, v1, Landroid/app/Activity;

    if-eqz v2, :cond_10

    check-cast v1, Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/app/Activity;->getTitle()Ljava/lang/CharSequence;

    move-result-object v1

    goto :goto_7

    :cond_10
    iget-object v1, p0, Lb/b/c/j;->l:Ljava/lang/CharSequence;

    .line 6
    :goto_7
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_13

    iget-object v2, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    if-eqz v2, :cond_11

    invoke-interface {v2, v1}, Lb/b/i/e0;->setWindowTitle(Ljava/lang/CharSequence;)V

    goto :goto_8

    .line 7
    :cond_11
    iget-object v2, p0, Lb/b/c/j;->j:Lb/b/c/a;

    if-eqz v2, :cond_12

    .line 8
    check-cast v2, Lb/b/c/t;

    .line 9
    iget-object v2, v2, Lb/b/c/t;->e:Lb/b/i/f0;

    invoke-interface {v2, v1}, Lb/b/i/f0;->setWindowTitle(Ljava/lang/CharSequence;)V

    goto :goto_8

    .line 10
    :cond_12
    iget-object v2, p0, Lb/b/c/j;->w:Landroid/widget/TextView;

    if-eqz v2, :cond_13

    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 11
    :cond_13
    :goto_8
    iget-object v1, p0, Lb/b/c/j;->v:Landroid/view/ViewGroup;

    invoke-virtual {v1, v8}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroidx/appcompat/widget/ContentFrameLayout;

    iget-object v2, p0, Lb/b/c/j;->g:Landroid/view/Window;

    invoke-virtual {v2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->getPaddingLeft()I

    move-result v3

    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    move-result v7

    invoke-virtual {v2}, Landroid/view/View;->getPaddingRight()I

    move-result v8

    invoke-virtual {v2}, Landroid/view/View;->getPaddingBottom()I

    move-result v2

    .line 12
    iget-object v9, v1, Landroidx/appcompat/widget/ContentFrameLayout;->h:Landroid/graphics/Rect;

    invoke-virtual {v9, v3, v7, v8, v2}, Landroid/graphics/Rect;->set(IIII)V

    .line 13
    sget-object v2, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v1}, Landroid/view/View;->isLaidOut()Z

    move-result v2

    if-eqz v2, :cond_14

    .line 14
    invoke-virtual {v1}, Landroid/widget/FrameLayout;->requestLayout()V

    .line 15
    :cond_14
    iget-object v2, p0, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-virtual {v2, v0}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v0

    const/16 v2, 0x7c

    invoke-virtual {v1}, Landroidx/appcompat/widget/ContentFrameLayout;->getMinWidthMajor()Landroid/util/TypedValue;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    const/16 v2, 0x7d

    invoke-virtual {v1}, Landroidx/appcompat/widget/ContentFrameLayout;->getMinWidthMinor()Landroid/util/TypedValue;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    const/16 v2, 0x7a

    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_15

    invoke-virtual {v1}, Landroidx/appcompat/widget/ContentFrameLayout;->getFixedWidthMajor()Landroid/util/TypedValue;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    :cond_15
    const/16 v2, 0x7b

    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_16

    invoke-virtual {v1}, Landroidx/appcompat/widget/ContentFrameLayout;->getFixedWidthMinor()Landroid/util/TypedValue;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    :cond_16
    const/16 v2, 0x78

    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_17

    invoke-virtual {v1}, Landroidx/appcompat/widget/ContentFrameLayout;->getFixedHeightMajor()Landroid/util/TypedValue;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    :cond_17
    const/16 v2, 0x79

    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_18

    invoke-virtual {v1}, Landroidx/appcompat/widget/ContentFrameLayout;->getFixedHeightMinor()Landroid/util/TypedValue;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    :cond_18
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {v1}, Landroid/widget/FrameLayout;->requestLayout()V

    .line 16
    iput-boolean v6, p0, Lb/b/c/j;->u:Z

    invoke-virtual {p0, v4}, Lb/b/c/j;->O(I)Lb/b/c/j$i;

    move-result-object v0

    iget-boolean v1, p0, Lb/b/c/j;->M:Z

    if-nez v1, :cond_1b

    iget-object v0, v0, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    if-nez v0, :cond_1b

    invoke-virtual {p0, v5}, Lb/b/c/j;->R(I)V

    goto :goto_9

    .line 17
    :cond_19
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "AppCompat does not support the current theme features: { windowActionBar: "

    invoke-static {v1}, Lc/a/a/a/a;->j(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-boolean v2, p0, Lb/b/c/j;->A:Z

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v2, ", windowActionBarOverlay: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v2, p0, Lb/b/c/j;->B:Z

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v2, ", android:windowIsFloating: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v2, p0, Lb/b/c/j;->D:Z

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v2, ", windowActionModeOverlay: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v2, p0, Lb/b/c/j;->C:Z

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v2, ", windowNoTitle: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v2, p0, Lb/b/c/j;->E:Z

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v2, " }"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1a
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "You need to use a Theme.AppCompat theme (or descendant) with this activity."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1b
    :goto_9
    return-void
.end method

.method public final L()V
    .locals 2

    iget-object v0, p0, Lb/b/c/j;->g:Landroid/view/Window;

    if-nez v0, :cond_0

    iget-object v0, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    instance-of v1, v0, Landroid/app/Activity;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {p0, v0}, Lb/b/c/j;->C(Landroid/view/Window;)V

    :cond_0
    iget-object v0, p0, Lb/b/c/j;->g:Landroid/view/Window;

    if-eqz v0, :cond_1

    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "We have not been given a Window"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public M(Landroid/view/Menu;)Lb/b/c/j$i;
    .locals 5

    iget-object v0, p0, Lb/b/c/j;->G:[Lb/b/c/j$i;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    array-length v2, v0

    goto :goto_0

    :cond_0
    move v2, v1

    :goto_0
    if-ge v1, v2, :cond_2

    aget-object v3, v0, v1

    if-eqz v3, :cond_1

    iget-object v4, v3, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    if-ne v4, p1, :cond_1

    return-object v3

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    return-object p1
.end method

.method public final N(Landroid/content/Context;)Lb/b/c/j$f;
    .locals 3

    iget-object v0, p0, Lb/b/c/j;->R:Lb/b/c/j$f;

    if-nez v0, :cond_1

    new-instance v0, Lb/b/c/j$g;

    .line 1
    sget-object v1, Lb/b/c/s;->d:Lb/b/c/s;

    if-nez v1, :cond_0

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    new-instance v1, Lb/b/c/s;

    const-string v2, "location"

    invoke-virtual {p1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/location/LocationManager;

    invoke-direct {v1, p1, v2}, Lb/b/c/s;-><init>(Landroid/content/Context;Landroid/location/LocationManager;)V

    sput-object v1, Lb/b/c/s;->d:Lb/b/c/s;

    :cond_0
    sget-object p1, Lb/b/c/s;->d:Lb/b/c/s;

    .line 2
    invoke-direct {v0, p0, p1}, Lb/b/c/j$g;-><init>(Lb/b/c/j;Lb/b/c/s;)V

    iput-object v0, p0, Lb/b/c/j;->R:Lb/b/c/j$f;

    :cond_1
    iget-object p1, p0, Lb/b/c/j;->R:Lb/b/c/j$f;

    return-object p1
.end method

.method public O(I)Lb/b/c/j$i;
    .locals 4

    iget-object v0, p0, Lb/b/c/j;->G:[Lb/b/c/j$i;

    if-eqz v0, :cond_0

    array-length v1, v0

    if-gt v1, p1, :cond_2

    :cond_0
    add-int/lit8 v1, p1, 0x1

    new-array v1, v1, [Lb/b/c/j$i;

    if-eqz v0, :cond_1

    array-length v2, v0

    const/4 v3, 0x0

    invoke-static {v0, v3, v1, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_1
    iput-object v1, p0, Lb/b/c/j;->G:[Lb/b/c/j$i;

    move-object v0, v1

    :cond_2
    aget-object v1, v0, p1

    if-nez v1, :cond_3

    new-instance v1, Lb/b/c/j$i;

    invoke-direct {v1, p1}, Lb/b/c/j$i;-><init>(I)V

    aput-object v1, v0, p1

    :cond_3
    return-object v1
.end method

.method public final P()Landroid/view/Window$Callback;
    .locals 1

    iget-object v0, p0, Lb/b/c/j;->g:Landroid/view/Window;

    invoke-virtual {v0}, Landroid/view/Window;->getCallback()Landroid/view/Window$Callback;

    move-result-object v0

    return-object v0
.end method

.method public final Q()V
    .locals 3

    invoke-virtual {p0}, Lb/b/c/j;->K()V

    iget-boolean v0, p0, Lb/b/c/j;->A:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, Lb/b/c/j;->j:Lb/b/c/a;

    if-eqz v0, :cond_0

    goto :goto_2

    :cond_0
    iget-object v0, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    instance-of v1, v0, Landroid/app/Activity;

    if-eqz v1, :cond_1

    new-instance v0, Lb/b/c/t;

    iget-object v1, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    check-cast v1, Landroid/app/Activity;

    iget-boolean v2, p0, Lb/b/c/j;->B:Z

    invoke-direct {v0, v1, v2}, Lb/b/c/t;-><init>(Landroid/app/Activity;Z)V

    :goto_0
    iput-object v0, p0, Lb/b/c/j;->j:Lb/b/c/a;

    goto :goto_1

    :cond_1
    instance-of v0, v0, Landroid/app/Dialog;

    if-eqz v0, :cond_2

    new-instance v0, Lb/b/c/t;

    iget-object v1, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    check-cast v1, Landroid/app/Dialog;

    invoke-direct {v0, v1}, Lb/b/c/t;-><init>(Landroid/app/Dialog;)V

    goto :goto_0

    :cond_2
    :goto_1
    iget-object v0, p0, Lb/b/c/j;->j:Lb/b/c/a;

    if-eqz v0, :cond_3

    iget-boolean v1, p0, Lb/b/c/j;->W:Z

    invoke-virtual {v0, v1}, Lb/b/c/a;->c(Z)V

    :cond_3
    :goto_2
    return-void
.end method

.method public final R(I)V
    .locals 3

    iget v0, p0, Lb/b/c/j;->U:I

    const/4 v1, 0x1

    shl-int p1, v1, p1

    or-int/2addr p1, v0

    iput p1, p0, Lb/b/c/j;->U:I

    iget-boolean p1, p0, Lb/b/c/j;->T:Z

    if-nez p1, :cond_0

    iget-object p1, p0, Lb/b/c/j;->g:Landroid/view/Window;

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    iget-object v0, p0, Lb/b/c/j;->V:Ljava/lang/Runnable;

    .line 1
    sget-object v2, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1, v0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 2
    iput-boolean v1, p0, Lb/b/c/j;->T:Z

    :cond_0
    return-void
.end method

.method public S(Landroid/content/Context;I)I
    .locals 2

    const/16 v0, -0x64

    const/4 v1, -0x1

    if-eq p2, v0, :cond_5

    if-eq p2, v1, :cond_4

    if-eqz p2, :cond_2

    const/4 v0, 0x1

    if-eq p2, v0, :cond_4

    const/4 v0, 0x2

    if-eq p2, v0, :cond_4

    const/4 v0, 0x3

    if-ne p2, v0, :cond_1

    .line 1
    iget-object p2, p0, Lb/b/c/j;->S:Lb/b/c/j$f;

    if-nez p2, :cond_0

    new-instance p2, Lb/b/c/j$e;

    invoke-direct {p2, p0, p1}, Lb/b/c/j$e;-><init>(Lb/b/c/j;Landroid/content/Context;)V

    iput-object p2, p0, Lb/b/c/j;->S:Lb/b/c/j$f;

    :cond_0
    iget-object p1, p0, Lb/b/c/j;->S:Lb/b/c/j$f;

    .line 2
    :goto_0
    invoke-virtual {p1}, Lb/b/c/j$f;->c()I

    move-result p1

    return p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p2

    const-string v0, "uimode"

    invoke-virtual {p2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/app/UiModeManager;

    invoke-virtual {p2}, Landroid/app/UiModeManager;->getNightMode()I

    move-result p2

    if-nez p2, :cond_3

    return v1

    :cond_3
    invoke-virtual {p0, p1}, Lb/b/c/j;->N(Landroid/content/Context;)Lb/b/c/j$f;

    move-result-object p1

    goto :goto_0

    :cond_4
    return p2

    :cond_5
    return v1
.end method

.method public final T(Lb/b/c/j$i;Landroid/view/KeyEvent;)V
    .locals 13

    iget-boolean v0, p1, Lb/b/c/j$i;->m:Z

    if-nez v0, :cond_1d

    iget-boolean v0, p0, Lb/b/c/j;->M:Z

    if-eqz v0, :cond_0

    goto/16 :goto_d

    :cond_0
    iget v0, p1, Lb/b/c/j$i;->a:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_2

    iget-object v0, p0, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->screenLayout:I

    and-int/lit8 v0, v0, 0xf

    const/4 v3, 0x4

    if-ne v0, v3, :cond_1

    move v0, v2

    goto :goto_0

    :cond_1
    move v0, v1

    :goto_0
    if-eqz v0, :cond_2

    return-void

    :cond_2
    invoke-virtual {p0}, Lb/b/c/j;->P()Landroid/view/Window$Callback;

    move-result-object v0

    if-eqz v0, :cond_3

    iget v3, p1, Lb/b/c/j$i;->a:I

    iget-object v4, p1, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    invoke-interface {v0, v3, v4}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {p0, p1, v2}, Lb/b/c/j;->F(Lb/b/c/j$i;Z)V

    return-void

    :cond_3
    iget-object v0, p0, Lb/b/c/j;->f:Landroid/content/Context;

    const-string v3, "window"

    invoke-virtual {v0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    if-nez v0, :cond_4

    return-void

    :cond_4
    invoke-virtual {p0, p1, p2}, Lb/b/c/j;->V(Lb/b/c/j$i;Landroid/view/KeyEvent;)Z

    move-result p2

    if-nez p2, :cond_5

    return-void

    :cond_5
    iget-object p2, p1, Lb/b/c/j$i;->e:Landroid/view/ViewGroup;

    const/4 v3, -0x1

    const/4 v4, -0x2

    if-eqz p2, :cond_7

    iget-boolean v5, p1, Lb/b/c/j$i;->o:Z

    if-eqz v5, :cond_6

    goto :goto_1

    :cond_6
    iget-object p2, p1, Lb/b/c/j$i;->g:Landroid/view/View;

    if-eqz p2, :cond_1b

    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p2

    if-eqz p2, :cond_1b

    iget p2, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    if-ne p2, v3, :cond_1b

    move v6, v3

    goto/16 :goto_b

    :cond_7
    :goto_1
    if-nez p2, :cond_c

    .line 1
    invoke-virtual {p0}, Lb/b/c/j;->Q()V

    iget-object p2, p0, Lb/b/c/j;->j:Lb/b/c/a;

    if-eqz p2, :cond_8

    .line 2
    invoke-virtual {p2}, Lb/b/c/a;->b()Landroid/content/Context;

    move-result-object p2

    goto :goto_2

    :cond_8
    const/4 p2, 0x0

    :goto_2
    if-nez p2, :cond_9

    iget-object p2, p0, Lb/b/c/j;->f:Landroid/content/Context;

    .line 3
    :cond_9
    new-instance v3, Landroid/util/TypedValue;

    invoke-direct {v3}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/res/Resources;->newTheme()Landroid/content/res/Resources$Theme;

    move-result-object v5

    invoke-virtual {p2}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    const v6, 0x7f040002

    invoke-virtual {v5, v6, v3, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v6, v3, Landroid/util/TypedValue;->resourceId:I

    if-eqz v6, :cond_a

    invoke-virtual {v5, v6, v2}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    :cond_a
    const v6, 0x7f040273

    invoke-virtual {v5, v6, v3, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v3, v3, Landroid/util/TypedValue;->resourceId:I

    if-eqz v3, :cond_b

    goto :goto_3

    :cond_b
    const v3, 0x7f130184

    :goto_3
    invoke-virtual {v5, v3, v2}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    new-instance v3, Lb/b/h/c;

    invoke-direct {v3, p2, v1}, Lb/b/h/c;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v3}, Lb/b/h/c;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p2

    invoke-virtual {p2, v5}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    iput-object v3, p1, Lb/b/c/j$i;->j:Landroid/content/Context;

    sget-object p2, Lb/b/b;->j:[I

    invoke-virtual {v3, p2}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object p2

    const/16 v3, 0x56

    invoke-virtual {p2, v3, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    iput v3, p1, Lb/b/c/j$i;->b:I

    invoke-virtual {p2, v2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    iput v3, p1, Lb/b/c/j$i;->d:I

    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 4
    new-instance p2, Lb/b/c/j$h;

    iget-object v3, p1, Lb/b/c/j$i;->j:Landroid/content/Context;

    invoke-direct {p2, p0, v3}, Lb/b/c/j$h;-><init>(Lb/b/c/j;Landroid/content/Context;)V

    iput-object p2, p1, Lb/b/c/j$i;->e:Landroid/view/ViewGroup;

    const/16 p2, 0x51

    iput p2, p1, Lb/b/c/j$i;->c:I

    goto :goto_4

    .line 5
    :cond_c
    iget-boolean v3, p1, Lb/b/c/j$i;->o:Z

    if-eqz v3, :cond_d

    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    move-result p2

    if-lez p2, :cond_d

    iget-object p2, p1, Lb/b/c/j$i;->e:Landroid/view/ViewGroup;

    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 6
    :cond_d
    :goto_4
    iget-object p2, p1, Lb/b/c/j$i;->g:Landroid/view/View;

    if-eqz p2, :cond_e

    iput-object p2, p1, Lb/b/c/j$i;->f:Landroid/view/View;

    goto :goto_5

    :cond_e
    iget-object p2, p1, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    if-nez p2, :cond_f

    goto :goto_6

    :cond_f
    iget-object p2, p0, Lb/b/c/j;->o:Lb/b/c/j$j;

    if-nez p2, :cond_10

    new-instance p2, Lb/b/c/j$j;

    invoke-direct {p2, p0}, Lb/b/c/j$j;-><init>(Lb/b/c/j;)V

    iput-object p2, p0, Lb/b/c/j;->o:Lb/b/c/j$j;

    :cond_10
    iget-object p2, p0, Lb/b/c/j;->o:Lb/b/c/j$j;

    .line 7
    iget-object v3, p1, Lb/b/c/j$i;->i:Lb/b/h/i/e;

    if-nez v3, :cond_11

    new-instance v3, Lb/b/h/i/e;

    iget-object v5, p1, Lb/b/c/j$i;->j:Landroid/content/Context;

    const v6, 0x7f0d0010

    invoke-direct {v3, v5, v6}, Lb/b/h/i/e;-><init>(Landroid/content/Context;I)V

    iput-object v3, p1, Lb/b/c/j$i;->i:Lb/b/h/i/e;

    .line 8
    iput-object p2, v3, Lb/b/h/i/e;->f:Lb/b/h/i/m$a;

    .line 9
    iget-object p2, p1, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    .line 10
    iget-object v5, p2, Lb/b/h/i/g;->a:Landroid/content/Context;

    invoke-virtual {p2, v3, v5}, Lb/b/h/i/g;->b(Lb/b/h/i/m;Landroid/content/Context;)V

    .line 11
    :cond_11
    iget-object p2, p1, Lb/b/c/j$i;->i:Lb/b/h/i/e;

    iget-object v3, p1, Lb/b/c/j$i;->e:Landroid/view/ViewGroup;

    .line 12
    iget-object v5, p2, Lb/b/h/i/e;->e:Landroidx/appcompat/view/menu/ExpandedMenuView;

    if-nez v5, :cond_13

    iget-object v5, p2, Lb/b/h/i/e;->c:Landroid/view/LayoutInflater;

    const v6, 0x7f0d000d

    invoke-virtual {v5, v6, v3, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroidx/appcompat/view/menu/ExpandedMenuView;

    iput-object v3, p2, Lb/b/h/i/e;->e:Landroidx/appcompat/view/menu/ExpandedMenuView;

    iget-object v3, p2, Lb/b/h/i/e;->g:Lb/b/h/i/e$a;

    if-nez v3, :cond_12

    new-instance v3, Lb/b/h/i/e$a;

    invoke-direct {v3, p2}, Lb/b/h/i/e$a;-><init>(Lb/b/h/i/e;)V

    iput-object v3, p2, Lb/b/h/i/e;->g:Lb/b/h/i/e$a;

    :cond_12
    iget-object v3, p2, Lb/b/h/i/e;->e:Landroidx/appcompat/view/menu/ExpandedMenuView;

    iget-object v5, p2, Lb/b/h/i/e;->g:Lb/b/h/i/e$a;

    invoke-virtual {v3, v5}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    iget-object v3, p2, Lb/b/h/i/e;->e:Landroidx/appcompat/view/menu/ExpandedMenuView;

    invoke-virtual {v3, p2}, Landroid/widget/ListView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    :cond_13
    iget-object p2, p2, Lb/b/h/i/e;->e:Landroidx/appcompat/view/menu/ExpandedMenuView;

    .line 13
    iput-object p2, p1, Lb/b/c/j$i;->f:Landroid/view/View;

    if-eqz p2, :cond_14

    :goto_5
    move p2, v2

    goto :goto_7

    :cond_14
    :goto_6
    move p2, v1

    :goto_7
    if-eqz p2, :cond_1c

    .line 14
    iget-object p2, p1, Lb/b/c/j$i;->f:Landroid/view/View;

    if-nez p2, :cond_15

    goto :goto_9

    :cond_15
    iget-object p2, p1, Lb/b/c/j$i;->g:Landroid/view/View;

    if-eqz p2, :cond_16

    goto :goto_8

    :cond_16
    iget-object p2, p1, Lb/b/c/j$i;->i:Lb/b/h/i/e;

    invoke-virtual {p2}, Lb/b/h/i/e;->a()Landroid/widget/ListAdapter;

    move-result-object p2

    check-cast p2, Lb/b/h/i/e$a;

    invoke-virtual {p2}, Lb/b/h/i/e$a;->getCount()I

    move-result p2

    if-lez p2, :cond_17

    :goto_8
    move p2, v2

    goto :goto_a

    :cond_17
    :goto_9
    move p2, v1

    :goto_a
    if-nez p2, :cond_18

    goto :goto_c

    .line 15
    :cond_18
    iget-object p2, p1, Lb/b/c/j$i;->f:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p2

    if-nez p2, :cond_19

    new-instance p2, Landroid/view/ViewGroup$LayoutParams;

    invoke-direct {p2, v4, v4}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    :cond_19
    iget v3, p1, Lb/b/c/j$i;->b:I

    iget-object v5, p1, Lb/b/c/j$i;->e:Landroid/view/ViewGroup;

    invoke-virtual {v5, v3}, Landroid/view/ViewGroup;->setBackgroundResource(I)V

    iget-object v3, p1, Lb/b/c/j$i;->f:Landroid/view/View;

    invoke-virtual {v3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    instance-of v5, v3, Landroid/view/ViewGroup;

    if-eqz v5, :cond_1a

    check-cast v3, Landroid/view/ViewGroup;

    iget-object v5, p1, Lb/b/c/j$i;->f:Landroid/view/View;

    invoke-virtual {v3, v5}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_1a
    iget-object v3, p1, Lb/b/c/j$i;->e:Landroid/view/ViewGroup;

    iget-object v5, p1, Lb/b/c/j$i;->f:Landroid/view/View;

    invoke-virtual {v3, v5, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    iget-object p2, p1, Lb/b/c/j$i;->f:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->hasFocus()Z

    move-result p2

    if-nez p2, :cond_1b

    iget-object p2, p1, Lb/b/c/j$i;->f:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->requestFocus()Z

    :cond_1b
    move v6, v4

    :goto_b
    iput-boolean v1, p1, Lb/b/c/j$i;->l:Z

    new-instance p2, Landroid/view/WindowManager$LayoutParams;

    const/4 v7, -0x2

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x3ea

    const/high16 v11, 0x820000

    const/4 v12, -0x3

    move-object v5, p2

    invoke-direct/range {v5 .. v12}, Landroid/view/WindowManager$LayoutParams;-><init>(IIIIIII)V

    iget v1, p1, Lb/b/c/j$i;->c:I

    iput v1, p2, Landroid/view/WindowManager$LayoutParams;->gravity:I

    iget v1, p1, Lb/b/c/j$i;->d:I

    iput v1, p2, Landroid/view/WindowManager$LayoutParams;->windowAnimations:I

    iget-object v1, p1, Lb/b/c/j$i;->e:Landroid/view/ViewGroup;

    invoke-interface {v0, v1, p2}, Landroid/view/WindowManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    iput-boolean v2, p1, Lb/b/c/j$i;->m:Z

    return-void

    :cond_1c
    :goto_c
    iput-boolean v2, p1, Lb/b/c/j$i;->o:Z

    :cond_1d
    :goto_d
    return-void
.end method

.method public final U(Lb/b/c/j$i;ILandroid/view/KeyEvent;I)Z
    .locals 2

    invoke-virtual {p3}, Landroid/view/KeyEvent;->isSystem()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    :cond_0
    iget-boolean v0, p1, Lb/b/c/j$i;->k:Z

    if-nez v0, :cond_1

    invoke-virtual {p0, p1, p3}, Lb/b/c/j;->V(Lb/b/c/j$i;Landroid/view/KeyEvent;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    iget-object v0, p1, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p2, p3, p4}, Lb/b/h/i/g;->performShortcut(ILandroid/view/KeyEvent;I)Z

    move-result v1

    :cond_2
    if-eqz v1, :cond_3

    const/4 p2, 0x1

    and-int/lit8 p3, p4, 0x1

    if-nez p3, :cond_3

    iget-object p3, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    if-nez p3, :cond_3

    invoke-virtual {p0, p1, p2}, Lb/b/c/j;->F(Lb/b/c/j$i;Z)V

    :cond_3
    return v1
.end method

.method public final V(Lb/b/c/j$i;Landroid/view/KeyEvent;)Z
    .locals 11

    iget-boolean v0, p0, Lb/b/c/j;->M:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    :cond_0
    iget-boolean v0, p1, Lb/b/c/j$i;->k:Z

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    return v2

    :cond_1
    iget-object v0, p0, Lb/b/c/j;->H:Lb/b/c/j$i;

    if-eqz v0, :cond_2

    if-eq v0, p1, :cond_2

    invoke-virtual {p0, v0, v1}, Lb/b/c/j;->F(Lb/b/c/j$i;Z)V

    :cond_2
    invoke-virtual {p0}, Lb/b/c/j;->P()Landroid/view/Window$Callback;

    move-result-object v0

    if-eqz v0, :cond_3

    iget v3, p1, Lb/b/c/j$i;->a:I

    invoke-interface {v0, v3}, Landroid/view/Window$Callback;->onCreatePanelView(I)Landroid/view/View;

    move-result-object v3

    iput-object v3, p1, Lb/b/c/j$i;->g:Landroid/view/View;

    :cond_3
    iget v3, p1, Lb/b/c/j$i;->a:I

    const/16 v4, 0x6c

    if-eqz v3, :cond_5

    if-ne v3, v4, :cond_4

    goto :goto_0

    :cond_4
    move v3, v1

    goto :goto_1

    :cond_5
    :goto_0
    move v3, v2

    :goto_1
    if-eqz v3, :cond_6

    iget-object v5, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    if-eqz v5, :cond_6

    invoke-interface {v5}, Lb/b/i/e0;->c()V

    :cond_6
    iget-object v5, p1, Lb/b/c/j$i;->g:Landroid/view/View;

    if-nez v5, :cond_18

    iget-object v5, p1, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    const/4 v6, 0x0

    if-eqz v5, :cond_7

    iget-boolean v7, p1, Lb/b/c/j$i;->p:Z

    if-eqz v7, :cond_12

    :cond_7
    if-nez v5, :cond_d

    .line 1
    iget-object v5, p0, Lb/b/c/j;->f:Landroid/content/Context;

    iget v7, p1, Lb/b/c/j$i;->a:I

    if-eqz v7, :cond_8

    if-ne v7, v4, :cond_c

    :cond_8
    iget-object v4, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    if-eqz v4, :cond_c

    new-instance v4, Landroid/util/TypedValue;

    invoke-direct {v4}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {v5}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v7

    const v8, 0x7f040009

    invoke-virtual {v7, v8, v4, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v8, v4, Landroid/util/TypedValue;->resourceId:I

    const v9, 0x7f04000a

    if-eqz v8, :cond_9

    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    invoke-virtual {v8}, Landroid/content/res/Resources;->newTheme()Landroid/content/res/Resources$Theme;

    move-result-object v8

    invoke-virtual {v8, v7}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    iget v10, v4, Landroid/util/TypedValue;->resourceId:I

    invoke-virtual {v8, v10, v2}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    invoke-virtual {v8, v9, v4, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    goto :goto_2

    :cond_9
    invoke-virtual {v7, v9, v4, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-object v8, v6

    :goto_2
    iget v9, v4, Landroid/util/TypedValue;->resourceId:I

    if-eqz v9, :cond_b

    if-nez v8, :cond_a

    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    invoke-virtual {v8}, Landroid/content/res/Resources;->newTheme()Landroid/content/res/Resources$Theme;

    move-result-object v8

    invoke-virtual {v8, v7}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    :cond_a
    iget v4, v4, Landroid/util/TypedValue;->resourceId:I

    invoke-virtual {v8, v4, v2}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    :cond_b
    if-eqz v8, :cond_c

    new-instance v4, Lb/b/h/c;

    invoke-direct {v4, v5, v1}, Lb/b/h/c;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v4}, Lb/b/h/c;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v5

    invoke-virtual {v5, v8}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    move-object v5, v4

    :cond_c
    new-instance v4, Lb/b/h/i/g;

    invoke-direct {v4, v5}, Lb/b/h/i/g;-><init>(Landroid/content/Context;)V

    .line 2
    iput-object p0, v4, Lb/b/h/i/g;->e:Lb/b/h/i/g$a;

    .line 3
    invoke-virtual {p1, v4}, Lb/b/c/j$i;->a(Lb/b/h/i/g;)V

    .line 4
    iget-object v4, p1, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    if-nez v4, :cond_d

    return v1

    :cond_d
    if-eqz v3, :cond_f

    iget-object v4, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    if-eqz v4, :cond_f

    iget-object v5, p0, Lb/b/c/j;->n:Lb/b/c/j$b;

    if-nez v5, :cond_e

    new-instance v5, Lb/b/c/j$b;

    invoke-direct {v5, p0}, Lb/b/c/j$b;-><init>(Lb/b/c/j;)V

    iput-object v5, p0, Lb/b/c/j;->n:Lb/b/c/j$b;

    :cond_e
    iget-object v5, p1, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    iget-object v7, p0, Lb/b/c/j;->n:Lb/b/c/j$b;

    invoke-interface {v4, v5, v7}, Lb/b/i/e0;->a(Landroid/view/Menu;Lb/b/h/i/m$a;)V

    :cond_f
    iget-object v4, p1, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    invoke-virtual {v4}, Lb/b/h/i/g;->A()V

    iget v4, p1, Lb/b/c/j$i;->a:I

    iget-object v5, p1, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    invoke-interface {v0, v4, v5}, Landroid/view/Window$Callback;->onCreatePanelMenu(ILandroid/view/Menu;)Z

    move-result v4

    if-nez v4, :cond_11

    invoke-virtual {p1, v6}, Lb/b/c/j$i;->a(Lb/b/h/i/g;)V

    if-eqz v3, :cond_10

    iget-object p1, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    if-eqz p1, :cond_10

    iget-object p2, p0, Lb/b/c/j;->n:Lb/b/c/j$b;

    invoke-interface {p1, v6, p2}, Lb/b/i/e0;->a(Landroid/view/Menu;Lb/b/h/i/m$a;)V

    :cond_10
    return v1

    :cond_11
    iput-boolean v1, p1, Lb/b/c/j$i;->p:Z

    :cond_12
    iget-object v4, p1, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    invoke-virtual {v4}, Lb/b/h/i/g;->A()V

    iget-object v4, p1, Lb/b/c/j$i;->q:Landroid/os/Bundle;

    if-eqz v4, :cond_13

    iget-object v5, p1, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    invoke-virtual {v5, v4}, Lb/b/h/i/g;->v(Landroid/os/Bundle;)V

    iput-object v6, p1, Lb/b/c/j$i;->q:Landroid/os/Bundle;

    :cond_13
    iget-object v4, p1, Lb/b/c/j$i;->g:Landroid/view/View;

    iget-object v5, p1, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    invoke-interface {v0, v1, v4, v5}, Landroid/view/Window$Callback;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    move-result v0

    if-nez v0, :cond_15

    if-eqz v3, :cond_14

    iget-object p2, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    if-eqz p2, :cond_14

    iget-object v0, p0, Lb/b/c/j;->n:Lb/b/c/j$b;

    invoke-interface {p2, v6, v0}, Lb/b/i/e0;->a(Landroid/view/Menu;Lb/b/h/i/m$a;)V

    :cond_14
    iget-object p1, p1, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    invoke-virtual {p1}, Lb/b/h/i/g;->z()V

    return v1

    :cond_15
    if-eqz p2, :cond_16

    invoke-virtual {p2}, Landroid/view/KeyEvent;->getDeviceId()I

    move-result p2

    goto :goto_3

    :cond_16
    const/4 p2, -0x1

    :goto_3
    invoke-static {p2}, Landroid/view/KeyCharacterMap;->load(I)Landroid/view/KeyCharacterMap;

    move-result-object p2

    invoke-virtual {p2}, Landroid/view/KeyCharacterMap;->getKeyboardType()I

    move-result p2

    if-eq p2, v2, :cond_17

    move p2, v2

    goto :goto_4

    :cond_17
    move p2, v1

    :goto_4
    iput-boolean p2, p1, Lb/b/c/j$i;->n:Z

    iget-object v0, p1, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    invoke-virtual {v0, p2}, Lb/b/h/i/g;->setQwertyMode(Z)V

    iget-object p2, p1, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    invoke-virtual {p2}, Lb/b/h/i/g;->z()V

    :cond_18
    iput-boolean v2, p1, Lb/b/c/j$i;->k:Z

    iput-boolean v1, p1, Lb/b/c/j$i;->l:Z

    iput-object p1, p0, Lb/b/c/j;->H:Lb/b/c/j$i;

    return v2
.end method

.method public final W()Z
    .locals 2

    iget-boolean v0, p0, Lb/b/c/j;->u:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lb/b/c/j;->v:Landroid/view/ViewGroup;

    if-eqz v0, :cond_0

    .line 1
    sget-object v1, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Landroid/view/View;->isLaidOut()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final X()V
    .locals 2

    iget-boolean v0, p0, Lb/b/c/j;->u:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Landroid/util/AndroidRuntimeException;

    const-string v1, "Window feature must be requested before adding content"

    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final Y(Lb/i/j/a0;Landroid/graphics/Rect;)I
    .locals 10

    invoke-virtual {p1}, Lb/i/j/a0;->d()I

    move-result p2

    iget-object v0, p0, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    const/16 v1, 0x8

    const/4 v2, 0x0

    if-eqz v0, :cond_f

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v0, :cond_f

    iget-object v0, p0, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    iget-object v3, p0, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v3}, Landroid/view/ViewGroup;->isShown()Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_d

    iget-object v3, p0, Lb/b/c/j;->X:Landroid/graphics/Rect;

    if-nez v3, :cond_0

    new-instance v3, Landroid/graphics/Rect;

    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    iput-object v3, p0, Lb/b/c/j;->X:Landroid/graphics/Rect;

    new-instance v3, Landroid/graphics/Rect;

    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    iput-object v3, p0, Lb/b/c/j;->Y:Landroid/graphics/Rect;

    :cond_0
    iget-object v3, p0, Lb/b/c/j;->X:Landroid/graphics/Rect;

    iget-object v5, p0, Lb/b/c/j;->Y:Landroid/graphics/Rect;

    invoke-virtual {p1}, Lb/i/j/a0;->b()I

    move-result v6

    invoke-virtual {p1}, Lb/i/j/a0;->d()I

    move-result v7

    invoke-virtual {p1}, Lb/i/j/a0;->c()I

    move-result v8

    invoke-virtual {p1}, Lb/i/j/a0;->a()I

    move-result p1

    invoke-virtual {v3, v6, v7, v8, p1}, Landroid/graphics/Rect;->set(IIII)V

    iget-object p1, p0, Lb/b/c/j;->v:Landroid/view/ViewGroup;

    invoke-static {p1, v3, v5}, Lb/b/i/g1;->a(Landroid/view/View;Landroid/graphics/Rect;Landroid/graphics/Rect;)V

    iget p1, v3, Landroid/graphics/Rect;->top:I

    iget v5, v3, Landroid/graphics/Rect;->left:I

    iget v3, v3, Landroid/graphics/Rect;->right:I

    iget-object v6, p0, Lb/b/c/j;->v:Landroid/view/ViewGroup;

    invoke-static {v6}, Lb/i/j/p;->i(Landroid/view/View;)Lb/i/j/a0;

    move-result-object v6

    if-nez v6, :cond_1

    move v7, v2

    goto :goto_0

    :cond_1
    invoke-virtual {v6}, Lb/i/j/a0;->b()I

    move-result v7

    :goto_0
    if-nez v6, :cond_2

    move v6, v2

    goto :goto_1

    :cond_2
    invoke-virtual {v6}, Lb/i/j/a0;->c()I

    move-result v6

    :goto_1
    iget v8, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    if-ne v8, p1, :cond_4

    iget v8, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    if-ne v8, v5, :cond_4

    iget v8, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    if-eq v8, v3, :cond_3

    goto :goto_2

    :cond_3
    move v3, v2

    goto :goto_3

    :cond_4
    :goto_2
    iput p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iput v5, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iput v3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    move v3, v4

    :goto_3
    if-lez p1, :cond_5

    iget-object p1, p0, Lb/b/c/j;->x:Landroid/view/View;

    if-nez p1, :cond_5

    new-instance p1, Landroid/view/View;

    iget-object v5, p0, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-direct {p1, v5}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, Lb/b/c/j;->x:Landroid/view/View;

    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    new-instance p1, Landroid/widget/FrameLayout$LayoutParams;

    iget v5, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    const/16 v8, 0x33

    const/4 v9, -0x1

    invoke-direct {p1, v9, v5, v8}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    iput v7, p1, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    iput v6, p1, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    iget-object v5, p0, Lb/b/c/j;->v:Landroid/view/ViewGroup;

    iget-object v6, p0, Lb/b/c/j;->x:Landroid/view/View;

    invoke-virtual {v5, v6, v9, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    goto :goto_4

    :cond_5
    iget-object p1, p0, Lb/b/c/j;->x:Landroid/view/View;

    if-eqz p1, :cond_7

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    iget v5, p1, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    iget v8, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    if-ne v5, v8, :cond_6

    iget v5, p1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    if-ne v5, v7, :cond_6

    iget v5, p1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    if-eq v5, v6, :cond_7

    :cond_6
    iput v8, p1, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    iput v7, p1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iput v6, p1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iget-object v5, p0, Lb/b/c/j;->x:Landroid/view/View;

    invoke-virtual {v5, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_7
    :goto_4
    iget-object p1, p0, Lb/b/c/j;->x:Landroid/view/View;

    if-eqz p1, :cond_8

    move v5, v4

    goto :goto_5

    :cond_8
    move v5, v2

    :goto_5
    if-eqz v5, :cond_b

    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    move-result p1

    if-eqz p1, :cond_b

    iget-object p1, p0, Lb/b/c/j;->x:Landroid/view/View;

    .line 1
    sget-object v6, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1}, Landroid/view/View;->getWindowSystemUiVisibility()I

    move-result v6

    and-int/lit16 v6, v6, 0x2000

    if-eqz v6, :cond_9

    goto :goto_6

    :cond_9
    move v4, v2

    :goto_6
    if-eqz v4, :cond_a

    .line 2
    iget-object v4, p0, Lb/b/c/j;->f:Landroid/content/Context;

    const v6, 0x7f060006

    goto :goto_7

    :cond_a
    iget-object v4, p0, Lb/b/c/j;->f:Landroid/content/Context;

    const v6, 0x7f060005

    .line 3
    :goto_7
    sget-object v7, Lb/i/c/a;->a:Ljava/lang/Object;

    invoke-static {v4, v6}, Lb/i/c/a$d;->a(Landroid/content/Context;I)I

    move-result v4

    .line 4
    invoke-virtual {p1, v4}, Landroid/view/View;->setBackgroundColor(I)V

    .line 5
    :cond_b
    iget-boolean p1, p0, Lb/b/c/j;->C:Z

    if-nez p1, :cond_c

    if-eqz v5, :cond_c

    move p2, v2

    :cond_c
    move v4, v3

    goto :goto_8

    :cond_d
    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    if-eqz p1, :cond_e

    iput v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    move v5, v2

    goto :goto_8

    :cond_e
    move v4, v2

    move v5, v4

    :goto_8
    if-eqz v4, :cond_10

    iget-object p1, p0, Lb/b/c/j;->q:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    goto :goto_9

    :cond_f
    move v5, v2

    :cond_10
    :goto_9
    iget-object p1, p0, Lb/b/c/j;->x:Landroid/view/View;

    if-eqz p1, :cond_12

    if-eqz v5, :cond_11

    move v1, v2

    :cond_11
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    :cond_12
    return p2
.end method

.method public a(Lb/b/h/i/g;Landroid/view/MenuItem;)Z
    .locals 2

    invoke-virtual {p0}, Lb/b/c/j;->P()Landroid/view/Window$Callback;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-boolean v1, p0, Lb/b/c/j;->M:Z

    if-nez v1, :cond_0

    invoke-virtual {p1}, Lb/b/h/i/g;->k()Lb/b/h/i/g;

    move-result-object p1

    invoke-virtual {p0, p1}, Lb/b/c/j;->M(Landroid/view/Menu;)Lb/b/c/j$i;

    move-result-object p1

    if-eqz p1, :cond_0

    iget p1, p1, Lb/b/c/j$i;->a:I

    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onMenuItemSelected(ILandroid/view/MenuItem;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public b(Lb/b/h/i/g;)V
    .locals 5

    .line 1
    iget-object p1, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eqz p1, :cond_3

    invoke-interface {p1}, Lb/b/i/e0;->g()Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->hasPermanentMenuKey()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    invoke-interface {p1}, Lb/b/i/e0;->d()Z

    move-result p1

    if-eqz p1, :cond_3

    :cond_0
    invoke-virtual {p0}, Lb/b/c/j;->P()Landroid/view/Window$Callback;

    move-result-object p1

    iget-object v2, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    invoke-interface {v2}, Lb/b/i/e0;->b()Z

    move-result v2

    const/16 v3, 0x6c

    if-eqz v2, :cond_1

    iget-object v0, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    invoke-interface {v0}, Lb/b/i/e0;->e()Z

    iget-boolean v0, p0, Lb/b/c/j;->M:Z

    if-nez v0, :cond_4

    invoke-virtual {p0, v1}, Lb/b/c/j;->O(I)Lb/b/c/j$i;

    move-result-object v0

    iget-object v0, v0, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    invoke-interface {p1, v3, v0}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    goto :goto_0

    :cond_1
    if-eqz p1, :cond_4

    iget-boolean v2, p0, Lb/b/c/j;->M:Z

    if-nez v2, :cond_4

    iget-boolean v2, p0, Lb/b/c/j;->T:Z

    if-eqz v2, :cond_2

    iget v2, p0, Lb/b/c/j;->U:I

    and-int/2addr v0, v2

    if-eqz v0, :cond_2

    iget-object v0, p0, Lb/b/c/j;->g:Landroid/view/Window;

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    iget-object v2, p0, Lb/b/c/j;->V:Ljava/lang/Runnable;

    invoke-virtual {v0, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    iget-object v0, p0, Lb/b/c/j;->V:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    :cond_2
    invoke-virtual {p0, v1}, Lb/b/c/j;->O(I)Lb/b/c/j$i;

    move-result-object v0

    iget-object v2, v0, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    if-eqz v2, :cond_4

    iget-boolean v4, v0, Lb/b/c/j$i;->p:Z

    if-nez v4, :cond_4

    iget-object v4, v0, Lb/b/c/j$i;->g:Landroid/view/View;

    invoke-interface {p1, v1, v4, v2}, Landroid/view/Window$Callback;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    move-result v1

    if-eqz v1, :cond_4

    iget-object v0, v0, Lb/b/c/j$i;->h:Lb/b/h/i/g;

    invoke-interface {p1, v3, v0}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    iget-object p1, p0, Lb/b/c/j;->m:Lb/b/i/e0;

    invoke-interface {p1}, Lb/b/i/e0;->f()Z

    goto :goto_0

    :cond_3
    invoke-virtual {p0, v1}, Lb/b/c/j;->O(I)Lb/b/c/j$i;

    move-result-object p1

    iput-boolean v0, p1, Lb/b/c/j$i;->o:Z

    invoke-virtual {p0, p1, v1}, Lb/b/c/j;->F(Lb/b/c/j$i;Z)V

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lb/b/c/j;->T(Lb/b/c/j$i;Landroid/view/KeyEvent;)V

    :cond_4
    :goto_0
    return-void
.end method

.method public c(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 2

    invoke-virtual {p0}, Lb/b/c/j;->K()V

    iget-object v0, p0, Lb/b/c/j;->v:Landroid/view/ViewGroup;

    const v1, 0x1020002

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    iget-object p1, p0, Lb/b/c/j;->h:Lb/b/c/j$d;

    .line 1
    iget-object p1, p1, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    .line 2
    invoke-interface {p1}, Landroid/view/Window$Callback;->onContentChanged()V

    return-void
.end method

.method public d()Z
    .locals 1

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lb/b/c/j;->B(Z)Z

    move-result v0

    return v0
.end method

.method public e(Landroid/content/Context;)Landroid/content/Context;
    .locals 9

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v1, 0x1

    iput-boolean v1, p0, Lb/b/c/j;->J:Z

    .line 1
    iget v2, p0, Lb/b/c/j;->N:I

    const/16 v3, -0x64

    if-eq v2, v3, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    sget v2, Lb/b/c/i;->b:I

    .line 3
    :goto_0
    invoke-virtual {p0, p1, v2}, Lb/b/c/j;->S(Landroid/content/Context;I)I

    move-result v2

    sget-boolean v3, Lb/b/c/j;->d0:Z

    const/4 v4, 0x0

    if-eqz v3, :cond_1

    instance-of v3, p1, Landroid/view/ContextThemeWrapper;

    if-eqz v3, :cond_1

    invoke-virtual {p0, p1, v2, v4}, Lb/b/c/j;->G(Landroid/content/Context;ILandroid/content/res/Configuration;)Landroid/content/res/Configuration;

    move-result-object v3

    :try_start_0
    move-object v5, p1

    check-cast v5, Landroid/view/ContextThemeWrapper;

    .line 4
    invoke-virtual {v5, v3}, Landroid/view/ContextThemeWrapper;->applyOverrideConfiguration(Landroid/content/res/Configuration;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    .line 5
    :catch_0
    :cond_1
    instance-of v3, p1, Lb/b/h/c;

    if-eqz v3, :cond_2

    invoke-virtual {p0, p1, v2, v4}, Lb/b/c/j;->G(Landroid/content/Context;ILandroid/content/res/Configuration;)Landroid/content/res/Configuration;

    move-result-object v3

    :try_start_1
    move-object v5, p1

    check-cast v5, Lb/b/h/c;

    invoke-virtual {v5, v3}, Lb/b/h/c;->a(Landroid/content/res/Configuration;)V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    return-object p1

    :catch_1
    :cond_2
    sget-boolean v3, Lb/b/c/j;->c0:Z

    if-nez v3, :cond_3

    return-object p1

    :cond_3
    new-instance v3, Landroid/content/res/Configuration;

    invoke-direct {v3}, Landroid/content/res/Configuration;-><init>()V

    const/4 v5, -0x1

    iput v5, v3, Landroid/content/res/Configuration;->uiMode:I

    const/4 v5, 0x0

    iput v5, v3, Landroid/content/res/Configuration;->fontScale:F

    .line 6
    invoke-virtual {p1, v3}, Landroid/content/Context;->createConfigurationContext(Landroid/content/res/Configuration;)Landroid/content/Context;

    move-result-object v3

    .line 7
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v3

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    invoke-virtual {v6}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v6

    iget v7, v6, Landroid/content/res/Configuration;->uiMode:I

    iput v7, v3, Landroid/content/res/Configuration;->uiMode:I

    invoke-virtual {v3, v6}, Landroid/content/res/Configuration;->equals(Landroid/content/res/Configuration;)Z

    move-result v7

    if-nez v7, :cond_1b

    .line 8
    new-instance v7, Landroid/content/res/Configuration;

    invoke-direct {v7}, Landroid/content/res/Configuration;-><init>()V

    iput v5, v7, Landroid/content/res/Configuration;->fontScale:F

    invoke-virtual {v3, v6}, Landroid/content/res/Configuration;->diff(Landroid/content/res/Configuration;)I

    move-result v5

    if-nez v5, :cond_4

    goto/16 :goto_2

    :cond_4
    iget v5, v3, Landroid/content/res/Configuration;->fontScale:F

    iget v8, v6, Landroid/content/res/Configuration;->fontScale:F

    cmpl-float v5, v5, v8

    if-eqz v5, :cond_5

    iput v8, v7, Landroid/content/res/Configuration;->fontScale:F

    :cond_5
    iget v5, v3, Landroid/content/res/Configuration;->mcc:I

    iget v8, v6, Landroid/content/res/Configuration;->mcc:I

    if-eq v5, v8, :cond_6

    iput v8, v7, Landroid/content/res/Configuration;->mcc:I

    :cond_6
    iget v5, v3, Landroid/content/res/Configuration;->mnc:I

    iget v8, v6, Landroid/content/res/Configuration;->mnc:I

    if-eq v5, v8, :cond_7

    iput v8, v7, Landroid/content/res/Configuration;->mnc:I

    :cond_7
    const/16 v5, 0x18

    if-lt v0, v5, :cond_8

    .line 9
    invoke-virtual {v3}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    move-result-object v5

    invoke-virtual {v6}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    move-result-object v8

    invoke-virtual {v5, v8}, Landroid/os/LocaleList;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9

    invoke-virtual {v7, v8}, Landroid/content/res/Configuration;->setLocales(Landroid/os/LocaleList;)V

    iget-object v5, v6, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    iput-object v5, v7, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    goto :goto_1

    .line 10
    :cond_8
    iget-object v5, v3, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    iget-object v8, v6, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 11
    invoke-static {v5, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9

    .line 12
    iget-object v5, v6, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    iput-object v5, v7, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    :cond_9
    :goto_1
    iget v5, v3, Landroid/content/res/Configuration;->touchscreen:I

    iget v8, v6, Landroid/content/res/Configuration;->touchscreen:I

    if-eq v5, v8, :cond_a

    iput v8, v7, Landroid/content/res/Configuration;->touchscreen:I

    :cond_a
    iget v5, v3, Landroid/content/res/Configuration;->keyboard:I

    iget v8, v6, Landroid/content/res/Configuration;->keyboard:I

    if-eq v5, v8, :cond_b

    iput v8, v7, Landroid/content/res/Configuration;->keyboard:I

    :cond_b
    iget v5, v3, Landroid/content/res/Configuration;->keyboardHidden:I

    iget v8, v6, Landroid/content/res/Configuration;->keyboardHidden:I

    if-eq v5, v8, :cond_c

    iput v8, v7, Landroid/content/res/Configuration;->keyboardHidden:I

    :cond_c
    iget v5, v3, Landroid/content/res/Configuration;->navigation:I

    iget v8, v6, Landroid/content/res/Configuration;->navigation:I

    if-eq v5, v8, :cond_d

    iput v8, v7, Landroid/content/res/Configuration;->navigation:I

    :cond_d
    iget v5, v3, Landroid/content/res/Configuration;->navigationHidden:I

    iget v8, v6, Landroid/content/res/Configuration;->navigationHidden:I

    if-eq v5, v8, :cond_e

    iput v8, v7, Landroid/content/res/Configuration;->navigationHidden:I

    :cond_e
    iget v5, v3, Landroid/content/res/Configuration;->orientation:I

    iget v8, v6, Landroid/content/res/Configuration;->orientation:I

    if-eq v5, v8, :cond_f

    iput v8, v7, Landroid/content/res/Configuration;->orientation:I

    :cond_f
    iget v5, v3, Landroid/content/res/Configuration;->screenLayout:I

    and-int/lit8 v5, v5, 0xf

    iget v8, v6, Landroid/content/res/Configuration;->screenLayout:I

    and-int/lit8 v8, v8, 0xf

    if-eq v5, v8, :cond_10

    iget v5, v7, Landroid/content/res/Configuration;->screenLayout:I

    or-int/2addr v5, v8

    iput v5, v7, Landroid/content/res/Configuration;->screenLayout:I

    :cond_10
    iget v5, v3, Landroid/content/res/Configuration;->screenLayout:I

    and-int/lit16 v5, v5, 0xc0

    iget v8, v6, Landroid/content/res/Configuration;->screenLayout:I

    and-int/lit16 v8, v8, 0xc0

    if-eq v5, v8, :cond_11

    iget v5, v7, Landroid/content/res/Configuration;->screenLayout:I

    or-int/2addr v5, v8

    iput v5, v7, Landroid/content/res/Configuration;->screenLayout:I

    :cond_11
    iget v5, v3, Landroid/content/res/Configuration;->screenLayout:I

    and-int/lit8 v5, v5, 0x30

    iget v8, v6, Landroid/content/res/Configuration;->screenLayout:I

    and-int/lit8 v8, v8, 0x30

    if-eq v5, v8, :cond_12

    iget v5, v7, Landroid/content/res/Configuration;->screenLayout:I

    or-int/2addr v5, v8

    iput v5, v7, Landroid/content/res/Configuration;->screenLayout:I

    :cond_12
    iget v5, v3, Landroid/content/res/Configuration;->screenLayout:I

    and-int/lit16 v5, v5, 0x300

    iget v8, v6, Landroid/content/res/Configuration;->screenLayout:I

    and-int/lit16 v8, v8, 0x300

    if-eq v5, v8, :cond_13

    iget v5, v7, Landroid/content/res/Configuration;->screenLayout:I

    or-int/2addr v5, v8

    iput v5, v7, Landroid/content/res/Configuration;->screenLayout:I

    :cond_13
    const/16 v5, 0x1a

    if-lt v0, v5, :cond_15

    .line 13
    iget v5, v3, Landroid/content/res/Configuration;->colorMode:I

    and-int/lit8 v5, v5, 0x3

    iget v8, v6, Landroid/content/res/Configuration;->colorMode:I

    and-int/lit8 v8, v8, 0x3

    if-eq v5, v8, :cond_14

    iget v5, v7, Landroid/content/res/Configuration;->colorMode:I

    or-int/2addr v5, v8

    iput v5, v7, Landroid/content/res/Configuration;->colorMode:I

    :cond_14
    iget v5, v3, Landroid/content/res/Configuration;->colorMode:I

    and-int/lit8 v5, v5, 0xc

    iget v8, v6, Landroid/content/res/Configuration;->colorMode:I

    and-int/lit8 v8, v8, 0xc

    if-eq v5, v8, :cond_15

    iget v5, v7, Landroid/content/res/Configuration;->colorMode:I

    or-int/2addr v5, v8

    iput v5, v7, Landroid/content/res/Configuration;->colorMode:I

    .line 14
    :cond_15
    iget v5, v3, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v5, v5, 0xf

    iget v8, v6, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v8, v8, 0xf

    if-eq v5, v8, :cond_16

    iget v5, v7, Landroid/content/res/Configuration;->uiMode:I

    or-int/2addr v5, v8

    iput v5, v7, Landroid/content/res/Configuration;->uiMode:I

    :cond_16
    iget v5, v3, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v5, v5, 0x30

    iget v8, v6, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v8, v8, 0x30

    if-eq v5, v8, :cond_17

    iget v5, v7, Landroid/content/res/Configuration;->uiMode:I

    or-int/2addr v5, v8

    iput v5, v7, Landroid/content/res/Configuration;->uiMode:I

    :cond_17
    iget v5, v3, Landroid/content/res/Configuration;->screenWidthDp:I

    iget v8, v6, Landroid/content/res/Configuration;->screenWidthDp:I

    if-eq v5, v8, :cond_18

    iput v8, v7, Landroid/content/res/Configuration;->screenWidthDp:I

    :cond_18
    iget v5, v3, Landroid/content/res/Configuration;->screenHeightDp:I

    iget v8, v6, Landroid/content/res/Configuration;->screenHeightDp:I

    if-eq v5, v8, :cond_19

    iput v8, v7, Landroid/content/res/Configuration;->screenHeightDp:I

    :cond_19
    iget v5, v3, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    iget v8, v6, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    if-eq v5, v8, :cond_1a

    iput v8, v7, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    .line 15
    :cond_1a
    iget v3, v3, Landroid/content/res/Configuration;->densityDpi:I

    iget v5, v6, Landroid/content/res/Configuration;->densityDpi:I

    if-eq v3, v5, :cond_1c

    iput v5, v7, Landroid/content/res/Configuration;->densityDpi:I

    goto :goto_2

    :cond_1b
    move-object v7, v4

    .line 16
    :cond_1c
    :goto_2
    invoke-virtual {p0, p1, v2, v7}, Lb/b/c/j;->G(Landroid/content/Context;ILandroid/content/res/Configuration;)Landroid/content/res/Configuration;

    move-result-object v2

    new-instance v3, Lb/b/h/c;

    const v5, 0x7f130190

    invoke-direct {v3, p1, v5}, Lb/b/h/c;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v3, v2}, Lb/b/h/c;->a(Landroid/content/res/Configuration;)V

    const/4 v2, 0x0

    :try_start_2
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p1
    :try_end_2
    .catch Ljava/lang/NullPointerException; {:try_start_2 .. :try_end_2} :catch_2

    if-eqz p1, :cond_1d

    move p1, v1

    goto :goto_3

    :catch_2
    :cond_1d
    move p1, v2

    :goto_3
    if-eqz p1, :cond_21

    invoke-virtual {v3}, Lb/b/h/c;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p1

    const/16 v5, 0x1d

    if-lt v0, v5, :cond_1e

    .line 17
    invoke-virtual {p1}, Landroid/content/res/Resources$Theme;->rebase()V

    goto :goto_7

    .line 18
    :cond_1e
    sget-object v0, Lb/i/c/b/i;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_3
    sget-boolean v5, Lb/i/c/b/i;->c:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-nez v5, :cond_1f

    :try_start_4
    const-class v5, Landroid/content/res/Resources$Theme;

    const-string v6, "rebase"

    new-array v7, v2, [Ljava/lang/Class;

    invoke-virtual {v5, v6, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    sput-object v5, Lb/i/c/b/i;->b:Ljava/lang/reflect/Method;

    invoke-virtual {v5, v1}, Ljava/lang/reflect/Method;->setAccessible(Z)V
    :try_end_4
    .catch Ljava/lang/NoSuchMethodException; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto :goto_4

    :catch_3
    move-exception v5

    :try_start_5
    const-string v6, "ResourcesCompat"

    const-string v7, "Failed to retrieve rebase() method"

    invoke-static {v6, v7, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_4
    sput-boolean v1, Lb/i/c/b/i;->c:Z

    :cond_1f
    sget-object v1, Lb/i/c/b/i;->b:Ljava/lang/reflect/Method;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    if-eqz v1, :cond_20

    :try_start_6
    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v1, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_6
    .catch Ljava/lang/IllegalAccessException; {:try_start_6 .. :try_end_6} :catch_5
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_6 .. :try_end_6} :catch_4
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    goto :goto_6

    :catch_4
    move-exception p1

    goto :goto_5

    :catch_5
    move-exception p1

    :goto_5
    :try_start_7
    const-string v1, "ResourcesCompat"

    const-string v2, "Failed to invoke rebase() method via reflection"

    invoke-static {v1, v2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    sput-object v4, Lb/i/c/b/i;->b:Ljava/lang/reflect/Method;

    :cond_20
    :goto_6
    monitor-exit v0

    goto :goto_7

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    throw p1

    :cond_21
    :goto_7
    return-object v3
.end method

.method public f(I)Landroid/view/View;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ">(I)TT;"
        }
    .end annotation

    invoke-virtual {p0}, Lb/b/c/j;->K()V

    iget-object v0, p0, Lb/b/c/j;->g:Landroid/view/Window;

    invoke-virtual {v0, p1}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public g()I
    .locals 1

    iget v0, p0, Lb/b/c/j;->N:I

    return v0
.end method

.method public h()Landroid/view/MenuInflater;
    .locals 2

    iget-object v0, p0, Lb/b/c/j;->k:Landroid/view/MenuInflater;

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lb/b/c/j;->Q()V

    new-instance v0, Lb/b/h/f;

    iget-object v1, p0, Lb/b/c/j;->j:Lb/b/c/a;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lb/b/c/a;->b()Landroid/content/Context;

    move-result-object v1

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lb/b/c/j;->f:Landroid/content/Context;

    :goto_0
    invoke-direct {v0, v1}, Lb/b/h/f;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lb/b/c/j;->k:Landroid/view/MenuInflater;

    :cond_1
    iget-object v0, p0, Lb/b/c/j;->k:Landroid/view/MenuInflater;

    return-object v0
.end method

.method public i()Lb/b/c/a;
    .locals 1

    invoke-virtual {p0}, Lb/b/c/j;->Q()V

    iget-object v0, p0, Lb/b/c/j;->j:Lb/b/c/a;

    return-object v0
.end method

.method public j()V
    .locals 2

    iget-object v0, p0, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/LayoutInflater;->getFactory()Landroid/view/LayoutInflater$Factory;

    move-result-object v1

    if-nez v1, :cond_0

    .line 1
    invoke-virtual {v0, p0}, Landroid/view/LayoutInflater;->setFactory2(Landroid/view/LayoutInflater$Factory2;)V

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0}, Landroid/view/LayoutInflater;->getFactory2()Landroid/view/LayoutInflater$Factory2;

    move-result-object v0

    instance-of v0, v0, Lb/b/c/j;

    if-nez v0, :cond_1

    const-string v0, "AppCompatDelegate"

    const-string v1, "The Activity\'s LayoutInflater already has a Factory installed so we can not install AppCompat\'s"

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    :goto_0
    return-void
.end method

.method public k()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb/b/c/j;->Q()V

    iget-object v0, p0, Lb/b/c/j;->j:Lb/b/c/a;

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lb/b/c/j;->R(I)V

    return-void
.end method

.method public l(Landroid/content/res/Configuration;)V
    .locals 3

    iget-boolean p1, p0, Lb/b/c/j;->A:Z

    if-eqz p1, :cond_0

    iget-boolean p1, p0, Lb/b/c/j;->u:Z

    if-eqz p1, :cond_0

    .line 1
    invoke-virtual {p0}, Lb/b/c/j;->Q()V

    iget-object p1, p0, Lb/b/c/j;->j:Lb/b/c/a;

    if-eqz p1, :cond_0

    .line 2
    check-cast p1, Lb/b/c/t;

    .line 3
    iget-object v0, p1, Lb/b/c/t;->a:Landroid/content/Context;

    .line 4
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const/high16 v1, 0x7f050000

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result v0

    .line 5
    invoke-virtual {p1, v0}, Lb/b/c/t;->f(Z)V

    .line 6
    :cond_0
    invoke-static {}, Lb/b/i/j;->a()Lb/b/i/j;

    move-result-object p1

    iget-object v0, p0, Lb/b/c/j;->f:Landroid/content/Context;

    .line 7
    monitor-enter p1

    :try_start_0
    iget-object v1, p1, Lb/b/i/j;->a:Lb/b/i/p0;

    .line 8
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v2, v1, Lb/b/i/p0;->d:Ljava/util/WeakHashMap;

    invoke-virtual {v2, v0}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb/f/e;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lb/f/e;->b()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_1
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 9
    monitor-exit p1

    const/4 p1, 0x0

    .line 10
    invoke-virtual {p0, p1}, Lb/b/c/j;->B(Z)Z

    return-void

    :catchall_0
    move-exception v0

    .line 11
    :try_start_3
    monitor-exit v1

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception v0

    monitor-exit p1

    throw v0
.end method

.method public m(Landroid/os/Bundle;)V
    .locals 3

    const/4 p1, 0x1

    iput-boolean p1, p0, Lb/b/c/j;->J:Z

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lb/b/c/j;->B(Z)Z

    invoke-virtual {p0}, Lb/b/c/j;->L()V

    iget-object v0, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    instance-of v1, v0, Landroid/app/Activity;

    if-eqz v1, :cond_2

    const/4 v1, 0x0

    :try_start_0
    check-cast v0, Landroid/app/Activity;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1

    .line 1
    :try_start_1
    invoke-virtual {v0}, Landroid/app/Activity;->getComponentName()Landroid/content/ComponentName;

    move-result-object v2

    invoke-static {v0, v2}, Lb/i/b/e;->w(Landroid/content/Context;Landroid/content/ComponentName;)Ljava/lang/String;

    move-result-object v1
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    :catch_0
    move-exception v0

    :try_start_2
    new-instance v2, Ljava/lang/IllegalArgumentException;

    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    throw v2
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_1

    :catch_1
    :goto_0
    if-eqz v1, :cond_1

    .line 2
    iget-object v0, p0, Lb/b/c/j;->j:Lb/b/c/a;

    if-nez v0, :cond_0

    .line 3
    iput-boolean p1, p0, Lb/b/c/j;->W:Z

    goto :goto_1

    :cond_0
    invoke-virtual {v0, p1}, Lb/b/c/a;->c(Z)V

    .line 4
    :cond_1
    :goto_1
    sget-object v0, Lb/b/c/i;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_3
    invoke-static {p0}, Lb/b/c/i;->t(Lb/b/c/i;)V

    sget-object v1, Lb/b/c/i;->c:Lb/f/c;

    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Lb/f/c;->add(Ljava/lang/Object;)Z

    monitor-exit v0

    goto :goto_2

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw p1

    .line 5
    :cond_2
    :goto_2
    iput-boolean p1, p0, Lb/b/c/j;->K:Z

    return-void
.end method

.method public n()V
    .locals 3

    sget-object v0, Lb/b/c/j;->a0:Lb/f/h;

    iget-object v1, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    instance-of v1, v1, Landroid/app/Activity;

    if-eqz v1, :cond_0

    .line 1
    sget-object v1, Lb/b/c/i;->d:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    invoke-static {p0}, Lb/b/c/i;->t(Lb/b/c/i;)V

    monitor-exit v1

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    .line 2
    :cond_0
    :goto_0
    iget-boolean v1, p0, Lb/b/c/j;->T:Z

    if-eqz v1, :cond_1

    iget-object v1, p0, Lb/b/c/j;->g:Landroid/view/Window;

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    iget-object v2, p0, Lb/b/c/j;->V:Ljava/lang/Runnable;

    invoke-virtual {v1, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    :cond_1
    const/4 v1, 0x0

    iput-boolean v1, p0, Lb/b/c/j;->L:Z

    const/4 v1, 0x1

    iput-boolean v1, p0, Lb/b/c/j;->M:Z

    iget v1, p0, Lb/b/c/j;->N:I

    const/16 v2, -0x64

    if-eq v1, v2, :cond_2

    iget-object v1, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    instance-of v2, v1, Landroid/app/Activity;

    if-eqz v2, :cond_2

    check-cast v1, Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    iget v2, p0, Lb/b/c/j;->N:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lb/f/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_2
    iget-object v1, p0, Lb/b/c/j;->e:Ljava/lang/Object;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lb/f/h;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_1
    iget-object v0, p0, Lb/b/c/j;->j:Lb/b/c/a;

    if-eqz v0, :cond_3

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    :cond_3
    iget-object v0, p0, Lb/b/c/j;->R:Lb/b/c/j$f;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lb/b/c/j$f;->a()V

    :cond_4
    iget-object v0, p0, Lb/b/c/j;->S:Lb/b/c/j$f;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Lb/b/c/j$f;->a()V

    :cond_5
    return-void
.end method

.method public o(Landroid/os/Bundle;)V
    .locals 0

    invoke-virtual {p0}, Lb/b/c/j;->K()V

    return-void
.end method

.method public final onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 6

    .line 1
    iget-object p1, p0, Lb/b/c/j;->Z:Lb/b/c/q;

    const/4 v0, 0x0

    if-nez p1, :cond_1

    iget-object p1, p0, Lb/b/c/j;->f:Landroid/content/Context;

    sget-object v1, Lb/b/b;->j:[I

    invoke-virtual {p1, v1}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object p1

    const/16 v1, 0x74

    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    new-instance p1, Lb/b/c/q;

    invoke-direct {p1}, Lb/b/c/q;-><init>()V

    goto :goto_0

    :cond_0
    :try_start_0
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    new-array v2, v0, [Ljava/lang/Class;

    invoke-virtual {v1, v2}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v1

    new-array v2, v0, [Ljava/lang/Object;

    invoke-virtual {v1, v2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb/b/c/q;

    iput-object v1, p0, Lb/b/c/j;->Z:Lb/b/c/q;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Failed to instantiate custom view inflater "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ". Falling back to default."

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v2, "AppCompatDelegate"

    invoke-static {v2, p1, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    new-instance p1, Lb/b/c/q;

    invoke-direct {p1}, Lb/b/c/q;-><init>()V

    :goto_0
    iput-object p1, p0, Lb/b/c/j;->Z:Lb/b/c/q;

    :cond_1
    :goto_1
    iget-object p1, p0, Lb/b/c/j;->Z:Lb/b/c/q;

    sget v1, Lb/b/i/f1;->a:I

    .line 2
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    sget-object v1, Lb/b/b;->y:[I

    invoke-virtual {p3, p4, v1, v0, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v1

    const/4 v2, 0x4

    invoke-virtual {v1, v2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    if-eqz v3, :cond_2

    const-string v4, "AppCompatViewInflater"

    const-string v5, "app:theme is now deprecated. Please move to using android:theme instead."

    invoke-static {v4, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    if-eqz v3, :cond_4

    instance-of v1, p3, Lb/b/h/c;

    if-eqz v1, :cond_3

    move-object v1, p3

    check-cast v1, Lb/b/h/c;

    .line 4
    iget v1, v1, Lb/b/h/c;->a:I

    if-eq v1, v3, :cond_4

    .line 5
    :cond_3
    new-instance v1, Lb/b/h/c;

    invoke-direct {v1, p3, v3}, Lb/b/h/c;-><init>(Landroid/content/Context;I)V

    goto :goto_2

    :cond_4
    move-object v1, p3

    .line 6
    :goto_2
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v3

    const/4 v4, -0x1

    const/4 v5, 0x1

    sparse-switch v3, :sswitch_data_0

    :goto_3
    move v2, v4

    goto/16 :goto_4

    :sswitch_0
    const-string v2, "Button"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_5

    goto :goto_3

    :cond_5
    const/16 v2, 0xd

    goto/16 :goto_4

    :sswitch_1
    const-string v2, "EditText"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    goto :goto_3

    :cond_6
    const/16 v2, 0xc

    goto/16 :goto_4

    :sswitch_2
    const-string v2, "CheckBox"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_7

    goto :goto_3

    :cond_7
    const/16 v2, 0xb

    goto/16 :goto_4

    :sswitch_3
    const-string v2, "AutoCompleteTextView"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_8

    goto :goto_3

    :cond_8
    const/16 v2, 0xa

    goto/16 :goto_4

    :sswitch_4
    const-string v2, "ImageView"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    goto :goto_3

    :cond_9
    const/16 v2, 0x9

    goto/16 :goto_4

    :sswitch_5
    const-string v2, "ToggleButton"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_a

    goto :goto_3

    :cond_a
    const/16 v2, 0x8

    goto/16 :goto_4

    :sswitch_6
    const-string v2, "RadioButton"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_b

    goto :goto_3

    :cond_b
    const/4 v2, 0x7

    goto :goto_4

    :sswitch_7
    const-string v2, "Spinner"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_c

    goto :goto_3

    :cond_c
    const/4 v2, 0x6

    goto :goto_4

    :sswitch_8
    const-string v2, "SeekBar"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    goto :goto_3

    :cond_d
    const/4 v2, 0x5

    goto :goto_4

    :sswitch_9
    const-string v3, "ImageButton"

    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_12

    goto :goto_3

    :sswitch_a
    const-string v2, "TextView"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_e

    goto/16 :goto_3

    :cond_e
    const/4 v2, 0x3

    goto :goto_4

    :sswitch_b
    const-string v2, "MultiAutoCompleteTextView"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_f

    goto/16 :goto_3

    :cond_f
    const/4 v2, 0x2

    goto :goto_4

    :sswitch_c
    const-string v2, "CheckedTextView"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_10

    goto/16 :goto_3

    :cond_10
    move v2, v5

    goto :goto_4

    :sswitch_d
    const-string v2, "RatingBar"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_11

    goto/16 :goto_3

    :cond_11
    move v2, v0

    :cond_12
    :goto_4
    packed-switch v2, :pswitch_data_0

    invoke-virtual {p1}, Lb/b/c/q;->f()Landroid/view/View;

    move-result-object v2

    goto :goto_6

    :pswitch_0
    invoke-virtual {p1, v1, p4}, Lb/b/c/q;->b(Landroid/content/Context;Landroid/util/AttributeSet;)Lb/b/i/f;

    move-result-object v2

    goto :goto_5

    .line 7
    :pswitch_1
    new-instance v2, Lb/b/i/k;

    invoke-direct {v2, v1, p4}, Lb/b/i/k;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto :goto_5

    .line 8
    :pswitch_2
    invoke-virtual {p1, v1, p4}, Lb/b/c/q;->c(Landroid/content/Context;Landroid/util/AttributeSet;)Lb/b/i/g;

    move-result-object v2

    goto :goto_5

    :pswitch_3
    invoke-virtual {p1, v1, p4}, Lb/b/c/q;->a(Landroid/content/Context;Landroid/util/AttributeSet;)Lb/b/i/d;

    move-result-object v2

    goto :goto_5

    .line 9
    :pswitch_4
    new-instance v2, Lb/b/i/n;

    .line 10
    invoke-direct {v2, v1, p4, v0}, Lb/b/i/n;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    goto :goto_5

    .line 11
    :pswitch_5
    new-instance v2, Lb/b/i/d0;

    invoke-direct {v2, v1, p4}, Lb/b/i/d0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto :goto_5

    .line 12
    :pswitch_6
    invoke-virtual {p1, v1, p4}, Lb/b/c/q;->d(Landroid/content/Context;Landroid/util/AttributeSet;)Lb/b/i/r;

    move-result-object v2

    goto :goto_5

    .line 13
    :pswitch_7
    new-instance v2, Lb/b/i/x;

    const v3, 0x7f0402c8

    .line 14
    invoke-direct {v2, v1, p4, v3}, Lb/b/i/x;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    goto :goto_5

    .line 15
    :pswitch_8
    new-instance v2, Lb/b/i/u;

    invoke-direct {v2, v1, p4}, Lb/b/i/u;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto :goto_5

    .line 16
    :pswitch_9
    new-instance v2, Lb/b/i/l;

    invoke-direct {v2, v1, p4}, Lb/b/i/l;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto :goto_5

    .line 17
    :pswitch_a
    invoke-virtual {p1, v1, p4}, Lb/b/c/q;->e(Landroid/content/Context;Landroid/util/AttributeSet;)Lb/b/i/b0;

    move-result-object v2

    goto :goto_5

    .line 18
    :pswitch_b
    new-instance v2, Lb/b/i/o;

    invoke-direct {v2, v1, p4}, Lb/b/i/o;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto :goto_5

    .line 19
    :pswitch_c
    new-instance v2, Lb/b/i/h;

    invoke-direct {v2, v1, p4}, Lb/b/i/h;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto :goto_5

    .line 20
    :pswitch_d
    new-instance v2, Lb/b/i/s;

    invoke-direct {v2, v1, p4}, Lb/b/i/s;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 21
    :goto_5
    invoke-virtual {p1, v2, p2}, Lb/b/c/q;->h(Landroid/view/View;Ljava/lang/String;)V

    :goto_6
    if-nez v2, :cond_17

    if-eq p3, v1, :cond_17

    const-string p3, "view"

    .line 22
    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    const/4 v2, 0x0

    if-eqz p3, :cond_13

    const-string p2, "class"

    invoke-interface {p4, v2, p2}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    :cond_13
    :try_start_1
    iget-object p3, p1, Lb/b/c/q;->a:[Ljava/lang/Object;

    aput-object v1, p3, v0

    aput-object p4, p3, v5

    const/16 p3, 0x2e

    invoke-virtual {p2, p3}, Ljava/lang/String;->indexOf(I)I

    move-result p3

    if-ne v4, p3, :cond_16

    move p3, v0

    :goto_7
    sget-object v3, Lb/b/c/q;->d:[Ljava/lang/String;

    array-length v4, v3

    if-ge p3, v4, :cond_15

    aget-object v3, v3, p3

    invoke-virtual {p1, v1, p2, v3}, Lb/b/c/q;->g(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;

    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v3, :cond_14

    iget-object p1, p1, Lb/b/c/q;->a:[Ljava/lang/Object;

    aput-object v2, p1, v0

    aput-object v2, p1, v5

    move-object v2, v3

    goto :goto_8

    :cond_14
    add-int/lit8 p3, p3, 0x1

    goto :goto_7

    :cond_15
    iget-object p1, p1, Lb/b/c/q;->a:[Ljava/lang/Object;

    aput-object v2, p1, v0

    aput-object v2, p1, v5

    goto :goto_8

    :cond_16
    :try_start_2
    invoke-virtual {p1, v1, p2, v2}, Lb/b/c/q;->g(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;

    move-result-object p2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    iget-object p1, p1, Lb/b/c/q;->a:[Ljava/lang/Object;

    aput-object v2, p1, v0

    aput-object v2, p1, v5

    move-object v2, p2

    goto :goto_8

    :catchall_1
    move-exception p2

    iget-object p1, p1, Lb/b/c/q;->a:[Ljava/lang/Object;

    aput-object v2, p1, v0

    aput-object v2, p1, v5

    throw p2

    :catch_0
    iget-object p1, p1, Lb/b/c/q;->a:[Ljava/lang/Object;

    aput-object v2, p1, v0

    aput-object v2, p1, v5

    :cond_17
    :goto_8
    if-eqz v2, :cond_1a

    .line 23
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    instance-of p2, p1, Landroid/content/ContextWrapper;

    if-eqz p2, :cond_1a

    .line 24
    sget-object p2, Lb/i/j/p;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v2}, Landroid/view/View;->hasOnClickListeners()Z

    move-result p2

    if-nez p2, :cond_18

    goto :goto_9

    .line 25
    :cond_18
    sget-object p2, Lb/b/c/q;->c:[I

    invoke-virtual {p1, p4, p2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_19

    new-instance p3, Lb/b/c/q$a;

    invoke-direct {p3, v2, p2}, Lb/b/c/q$a;-><init>(Landroid/view/View;Ljava/lang/String;)V

    invoke-virtual {v2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_19
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_1a
    :goto_9
    return-object v2

    nop

    :sswitch_data_0
    .sparse-switch
        -0x7404ceea -> :sswitch_d
        -0x56c015e7 -> :sswitch_c
        -0x503aa7ad -> :sswitch_b
        -0x37f7066e -> :sswitch_a
        -0x37e04bb3 -> :sswitch_9
        -0x274065a5 -> :sswitch_8
        -0x1440b607 -> :sswitch_7
        0x2e46a6ed -> :sswitch_6
        0x2fa453c6 -> :sswitch_5
        0x431b5280 -> :sswitch_4
        0x5445f9ba -> :sswitch_3
        0x5f7507c3 -> :sswitch_2
        0x63577677 -> :sswitch_1
        0x77471352 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0, p1, p2, p3}, Lb/b/c/j;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public p()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lb/b/c/j;->Q()V

    iget-object v0, p0, Lb/b/c/j;->j:Lb/b/c/a;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    .line 2
    check-cast v0, Lb/b/c/t;

    .line 3
    iput-boolean v1, v0, Lb/b/c/t;->u:Z

    :cond_0
    return-void
.end method

.method public q(Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method public r()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lb/b/c/j;->L:Z

    invoke-virtual {p0}, Lb/b/c/j;->d()Z

    return-void
.end method

.method public s()V
    .locals 2

    const/4 v0, 0x0

    iput-boolean v0, p0, Lb/b/c/j;->L:Z

    .line 1
    invoke-virtual {p0}, Lb/b/c/j;->Q()V

    iget-object v1, p0, Lb/b/c/j;->j:Lb/b/c/a;

    if-eqz v1, :cond_0

    .line 2
    check-cast v1, Lb/b/c/t;

    .line 3
    iput-boolean v0, v1, Lb/b/c/t;->u:Z

    iget-object v0, v1, Lb/b/c/t;->t:Lb/b/h/g;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lb/b/h/g;->a()V

    :cond_0
    return-void
.end method

.method public u(I)Z
    .locals 5

    const-string v0, "AppCompatDelegate"

    const/16 v1, 0x8

    const/16 v2, 0x6d

    const/16 v3, 0x6c

    if-ne p1, v1, :cond_0

    const-string p1, "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature."

    .line 1
    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    move p1, v3

    goto :goto_0

    :cond_0
    const/16 v1, 0x9

    if-ne p1, v1, :cond_1

    const-string p1, "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature."

    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    move p1, v2

    .line 2
    :cond_1
    :goto_0
    iget-boolean v0, p0, Lb/b/c/j;->E:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    if-ne p1, v3, :cond_2

    return v1

    :cond_2
    iget-boolean v0, p0, Lb/b/c/j;->A:Z

    const/4 v4, 0x1

    if-eqz v0, :cond_3

    if-ne p1, v4, :cond_3

    iput-boolean v1, p0, Lb/b/c/j;->A:Z

    :cond_3
    if-eq p1, v4, :cond_9

    const/4 v0, 0x2

    if-eq p1, v0, :cond_8

    const/4 v0, 0x5

    if-eq p1, v0, :cond_7

    const/16 v0, 0xa

    if-eq p1, v0, :cond_6

    if-eq p1, v3, :cond_5

    if-eq p1, v2, :cond_4

    iget-object v0, p0, Lb/b/c/j;->g:Landroid/view/Window;

    invoke-virtual {v0, p1}, Landroid/view/Window;->requestFeature(I)Z

    move-result p1

    return p1

    :cond_4
    invoke-virtual {p0}, Lb/b/c/j;->X()V

    iput-boolean v4, p0, Lb/b/c/j;->B:Z

    return v4

    :cond_5
    invoke-virtual {p0}, Lb/b/c/j;->X()V

    iput-boolean v4, p0, Lb/b/c/j;->A:Z

    return v4

    :cond_6
    invoke-virtual {p0}, Lb/b/c/j;->X()V

    iput-boolean v4, p0, Lb/b/c/j;->C:Z

    return v4

    :cond_7
    invoke-virtual {p0}, Lb/b/c/j;->X()V

    iput-boolean v4, p0, Lb/b/c/j;->z:Z

    return v4

    :cond_8
    invoke-virtual {p0}, Lb/b/c/j;->X()V

    iput-boolean v4, p0, Lb/b/c/j;->y:Z

    return v4

    :cond_9
    invoke-virtual {p0}, Lb/b/c/j;->X()V

    iput-boolean v4, p0, Lb/b/c/j;->E:Z

    return v4
.end method

.method public v(I)V
    .locals 2

    invoke-virtual {p0}, Lb/b/c/j;->K()V

    iget-object v0, p0, Lb/b/c/j;->v:Landroid/view/ViewGroup;

    const v1, 0x1020002

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    iget-object v1, p0, Lb/b/c/j;->f:Landroid/content/Context;

    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    invoke-virtual {v1, p1, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    iget-object p1, p0, Lb/b/c/j;->h:Lb/b/c/j$d;

    .line 1
    iget-object p1, p1, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    .line 2
    invoke-interface {p1}, Landroid/view/Window$Callback;->onContentChanged()V

    return-void
.end method

.method public w(Landroid/view/View;)V
    .locals 2

    invoke-virtual {p0}, Lb/b/c/j;->K()V

    iget-object v0, p0, Lb/b/c/j;->v:Landroid/view/ViewGroup;

    const v1, 0x1020002

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    iget-object p1, p0, Lb/b/c/j;->h:Lb/b/c/j$d;

    .line 1
    iget-object p1, p1, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    .line 2
    invoke-interface {p1}, Landroid/view/Window$Callback;->onContentChanged()V

    return-void
.end method

.method public x(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 2

    invoke-virtual {p0}, Lb/b/c/j;->K()V

    iget-object v0, p0, Lb/b/c/j;->v:Landroid/view/ViewGroup;

    const v1, 0x1020002

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    invoke-virtual {v0, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    iget-object p1, p0, Lb/b/c/j;->h:Lb/b/c/j$d;

    .line 1
    iget-object p1, p1, Lb/b/h/h;->b:Landroid/view/Window$Callback;

    .line 2
    invoke-interface {p1}, Landroid/view/Window$Callback;->onContentChanged()V

    return-void
.end method

.method public z(I)V
    .locals 0

    iput p1, p0, Lb/b/c/j;->O:I

    return-void
.end method
