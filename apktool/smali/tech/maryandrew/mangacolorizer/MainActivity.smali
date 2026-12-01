.class public Ltech/maryandrew/mangacolorizer/MainActivity;
.super Lb/b/c/g;
.source ""


# static fields
.field public static final synthetic r:I


# instance fields
.field public final o:Landroid/os/Handler;

.field public p:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

.field public q:Z


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "native-lib"

    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lb/b/c/g;-><init>()V

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/MainActivity;->o:Landroid/os/Handler;

    const/4 v0, 0x0

    iput-boolean v0, p0, Ltech/maryandrew/mangacolorizer/MainActivity;->q:Z

    return-void
.end method


# virtual methods
.method public onBackPressed()V
    .locals 4

    iget-boolean v0, p0, Ltech/maryandrew/mangacolorizer/MainActivity;->q:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/app/Activity;->finishAndRemoveTask()V

    .line 1
    iget-object v0, p0, Landroidx/activity/ComponentActivity;->g:Landroidx/activity/OnBackPressedDispatcher;

    invoke-virtual {v0}, Landroidx/activity/OnBackPressedDispatcher;->a()V

    return-void

    :cond_0
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Ltech/maryandrew/mangacolorizer/MainActivity;->q:Z

    const v0, 0x7f1200b4

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/MainActivity;->o:Landroid/os/Handler;

    new-instance v1, Ltech/maryandrew/mangacolorizer/MainActivity$a;

    invoke-direct {v1, p0}, Ltech/maryandrew/mangacolorizer/MainActivity$a;-><init>(Ltech/maryandrew/mangacolorizer/MainActivity;)V

    const-wide/16 v2, 0x7d0

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 5

    invoke-super {p0, p1}, Lb/m/b/p;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f0d001e

    invoke-virtual {p0, p1}, Lb/b/c/g;->setContentView(I)V

    const p1, 0x7f0a006d

    invoke-virtual {p0, p1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/MainActivity;->p:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    const-string p1, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 1
    invoke-static {p0, p1}, Lb/i/c/a;->a(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v3, "permission not granted,asking for permission"

    invoke-virtual {v0, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object p1

    const/16 v0, 0x64

    .line 2
    sget v3, Lb/i/b/b;->b:I

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_2

    aget-object v4, p1, v3

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_1

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Permission request for permissions "

    invoke-static {v1}, Lc/a/a/a/a;->j(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v2, " must not contain null or empty values"

    invoke-static {v1, p1, v2}, Lc/a/a/a/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-virtual {p0, p1, v0}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    .line 3
    :goto_1
    invoke-virtual {p0}, Ltech/maryandrew/mangacolorizer/MainActivity;->y()V

    new-instance p1, Ljava/io/File;

    invoke-static {}, Landroid/os/Environment;->getDataDirectory()Ljava/io/File;

    move-result-object v0

    const-string v3, "Comic"

    invoke-direct {p1, v0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {p1}, Ljava/io/File;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 4
    invoke-static {p0}, Ltech/maryandrew/mangacolorizer/Utils;->j(Landroid/content/Context;)Z

    move-result p1

    const/4 v0, 0x2

    if-eqz p1, :cond_3

    .line 5
    :try_start_0
    invoke-static {v0}, Lb/b/c/i;->y(I)V

    goto :goto_2

    :cond_3
    invoke-static {v1}, Lb/b/c/i;->y(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    .line 6
    :goto_2
    invoke-static {p0}, Ltech/maryandrew/mangacolorizer/Utils;->o(Landroid/content/Context;)V

    const-string p1, "shared preferences"

    .line 7
    invoke-virtual {p0, p1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    new-instance v2, Lc/d/e/i;

    invoke-direct {v2}, Lc/d/e/i;-><init>()V

    const/4 v3, 0x0

    const-string v4, "favBookNames"

    invoke-interface {p1, v4, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v3, Le/a/a/v;

    invoke-direct {v3}, Le/a/a/v;-><init>()V

    .line 8
    iget-object v3, v3, Lc/d/e/b0/a;->b:Ljava/lang/reflect/Type;

    .line 9
    new-instance v4, Ljava/util/HashSet;

    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    sput-object v4, Ltech/maryandrew/mangacolorizer/Utils;->e:Ljava/util/Set;

    invoke-virtual {v2, p1, v3}, Lc/d/e/i;->b(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Set;

    sput-object p1, Ltech/maryandrew/mangacolorizer/Utils;->e:Ljava/util/Set;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    sget-object v2, Ltech/maryandrew/mangacolorizer/Utils;->e:Ljava/util/Set;

    if-eqz v2, :cond_5

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    sget-object v4, Ltech/maryandrew/mangacolorizer/Utils;->f:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    new-instance v4, Le/a/a/c;

    invoke-direct {v4, v3}, Le/a/a/c;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_4
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_5
    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    sput-object v2, Ltech/maryandrew/mangacolorizer/Utils;->e:Ljava/util/Set;

    :cond_6
    sput-object p1, Ltech/maryandrew/mangacolorizer/Utils;->h:Ljava/util/ArrayList;

    .line 10
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/MainActivity;->p:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    const v2, 0x7f0a0108

    invoke-virtual {p1, v2}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->setSelectedItemId(I)V

    invoke-virtual {p0}, Lb/m/b/p;->p()Lb/m/b/c0;

    move-result-object p1

    .line 11
    new-instance v3, Lb/m/b/a;

    invoke-direct {v3, p1}, Lb/m/b/a;-><init>(Lb/m/b/c0;)V

    .line 12
    new-instance p1, Le/a/a/j;

    invoke-direct {p1}, Le/a/a/j;-><init>()V

    const v4, 0x7f0a00f4

    invoke-virtual {v3, v4, p1}, Lb/m/b/k0;->e(ILb/m/b/m;)Lb/m/b/k0;

    invoke-virtual {v3}, Lb/m/b/a;->c()I

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    if-eqz p1, :cond_a

    const-string v3, "fragId"

    invoke-virtual {p1, v3, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result p1

    if-eq p1, v1, :cond_b

    if-ne p1, v0, :cond_7

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/MainActivity;->p:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    const v3, 0x7f0a00e7

    invoke-virtual {v0, v3}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->setSelectedItemId(I)V

    invoke-virtual {p0}, Lb/m/b/p;->p()Lb/m/b/c0;

    move-result-object v0

    .line 13
    new-instance v3, Lb/m/b/a;

    invoke-direct {v3, v0}, Lb/m/b/a;-><init>(Lb/m/b/c0;)V

    .line 14
    new-instance v0, Le/a/a/b0;

    invoke-direct {v0}, Le/a/a/b0;-><init>()V

    invoke-virtual {v3, v4, v0}, Lb/m/b/k0;->e(ILb/m/b/m;)Lb/m/b/k0;

    invoke-virtual {v3}, Lb/m/b/a;->c()I

    :cond_7
    if-ne p1, v1, :cond_8

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/MainActivity;->p:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    invoke-virtual {v0, v2}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->setSelectedItemId(I)V

    invoke-virtual {p0}, Lb/m/b/p;->p()Lb/m/b/c0;

    move-result-object v0

    .line 15
    new-instance v1, Lb/m/b/a;

    invoke-direct {v1, v0}, Lb/m/b/a;-><init>(Lb/m/b/c0;)V

    .line 16
    new-instance v0, Le/a/a/j;

    invoke-direct {v0}, Le/a/a/j;-><init>()V

    invoke-virtual {v1, v4, v0}, Lb/m/b/k0;->e(ILb/m/b/m;)Lb/m/b/k0;

    invoke-virtual {v1}, Lb/m/b/a;->c()I

    :cond_8
    const/4 v0, 0x3

    if-ne p1, v0, :cond_9

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/MainActivity;->p:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    const v1, 0x7f0a01bb

    invoke-virtual {v0, v1}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->setSelectedItemId(I)V

    invoke-virtual {p0}, Lb/m/b/p;->p()Lb/m/b/c0;

    move-result-object v0

    .line 17
    new-instance v1, Lb/m/b/a;

    invoke-direct {v1, v0}, Lb/m/b/a;-><init>(Lb/m/b/c0;)V

    .line 18
    new-instance v0, Le/a/a/t;

    invoke-direct {v0}, Le/a/a/t;-><init>()V

    invoke-virtual {v1, v4, v0}, Lb/m/b/k0;->e(ILb/m/b/m;)Lb/m/b/k0;

    invoke-virtual {v1}, Lb/m/b/a;->c()I

    :cond_9
    const/4 v0, 0x4

    if-ne p1, v0, :cond_b

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/MainActivity;->p:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    const v0, 0x7f0a017c

    invoke-virtual {p1, v0}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->setSelectedItemId(I)V

    invoke-virtual {p0}, Lb/m/b/p;->p()Lb/m/b/c0;

    move-result-object p1

    .line 19
    new-instance v0, Lb/m/b/a;

    invoke-direct {v0, p1}, Lb/m/b/a;-><init>(Lb/m/b/c0;)V

    .line 20
    new-instance p1, Le/a/a/o;

    invoke-direct {p1}, Le/a/a/o;-><init>()V

    goto :goto_4

    :cond_a
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/MainActivity;->p:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    invoke-virtual {p1, v2}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->setSelectedItemId(I)V

    invoke-virtual {p0}, Lb/m/b/p;->p()Lb/m/b/c0;

    move-result-object p1

    .line 21
    new-instance v0, Lb/m/b/a;

    invoke-direct {v0, p1}, Lb/m/b/a;-><init>(Lb/m/b/c0;)V

    .line 22
    new-instance p1, Le/a/a/j;

    invoke-direct {p1}, Le/a/a/j;-><init>()V

    :goto_4
    invoke-virtual {v0, v4, p1}, Lb/m/b/k0;->e(ILb/m/b/m;)Lb/m/b/k0;

    invoke-virtual {v0}, Lb/m/b/a;->c()I

    :cond_b
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/MainActivity;->p:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    new-instance v0, Ltech/maryandrew/mangacolorizer/MainActivity$b;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/MainActivity$b;-><init>(Ltech/maryandrew/mangacolorizer/MainActivity;)V

    invoke-virtual {p1, v0}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->setOnNavigationItemSelectedListener(Lcom/google/android/material/bottomnavigation/BottomNavigationView$b;)V

    return-void
.end method

.method public onResume()V
    .locals 3

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v1, "onResumeCalled"

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    invoke-super {p0}, Lb/m/b/p;->onResume()V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/MainActivity;->p:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    invoke-virtual {v0}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->getSelectedItemId()I

    move-result v0

    const v1, 0x7f0a017c

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, Lb/m/b/p;->p()Lb/m/b/c0;

    move-result-object v0

    .line 1
    new-instance v1, Lb/m/b/a;

    invoke-direct {v1, v0}, Lb/m/b/a;-><init>(Lb/m/b/c0;)V

    const v0, 0x7f0a00f4

    .line 2
    new-instance v2, Le/a/a/o;

    invoke-direct {v2}, Le/a/a/o;-><init>()V

    invoke-virtual {v1, v0, v2}, Lb/m/b/k0;->e(ILb/m/b/m;)Lb/m/b/k0;

    invoke-virtual {v1}, Lb/m/b/k0;->c()I

    return-void

    :cond_0
    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/MainActivity;->p:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    invoke-virtual {v0}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->getSelectedItemId()I

    move-result v0

    const v1, 0x7f0a0108

    if-ne v0, v1, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/MainActivity;->p:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    invoke-virtual {v0}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->getSelectedItemId()I

    move-result v0

    invoke-virtual {p0, v0}, Ltech/maryandrew/mangacolorizer/MainActivity;->z(I)V

    return-void
.end method

.method public final y()V
    .locals 3

    new-instance v0, Ljava/io/File;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p0}, Ltech/maryandrew/mangacolorizer/Utils;->e(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "/Comic/"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v2, "already exists in "

    invoke-static {v2}, Lc/a/a/a/a;->j(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v1, "dir created"

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final z(I)V
    .locals 2

    sparse-switch p1, :sswitch_data_0

    const/4 p1, 0x0

    goto :goto_0

    :sswitch_0
    new-instance p1, Le/a/a/t;

    invoke-direct {p1}, Le/a/a/t;-><init>()V

    goto :goto_0

    :sswitch_1
    new-instance p1, Le/a/a/o;

    invoke-direct {p1}, Le/a/a/o;-><init>()V

    goto :goto_0

    :sswitch_2
    new-instance p1, Le/a/a/j;

    invoke-direct {p1}, Le/a/a/j;-><init>()V

    goto :goto_0

    :sswitch_3
    new-instance p1, Le/a/a/b0;

    invoke-direct {p1}, Le/a/a/b0;-><init>()V

    :goto_0
    invoke-virtual {p0}, Lb/m/b/p;->p()Lb/m/b/c0;

    move-result-object v0

    .line 1
    new-instance v1, Lb/m/b/a;

    invoke-direct {v1, v0}, Lb/m/b/a;-><init>(Lb/m/b/c0;)V

    const v0, 0x7f0a00f4

    .line 2
    invoke-virtual {v1, v0, p1}, Lb/m/b/k0;->e(ILb/m/b/m;)Lb/m/b/k0;

    invoke-virtual {v1}, Lb/m/b/k0;->c()I

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x7f0a00e7 -> :sswitch_3
        0x7f0a0108 -> :sswitch_2
        0x7f0a017c -> :sswitch_1
        0x7f0a01bb -> :sswitch_0
    .end sparse-switch
.end method
